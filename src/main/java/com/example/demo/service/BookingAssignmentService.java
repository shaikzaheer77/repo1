package com.example.demo.service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.demo.model.AssignmentStatus;
import com.example.demo.model.Booking;
import com.example.demo.model.BookingAssignment;
import com.example.demo.model.Helper;
import com.example.demo.model.HelperStatus;
import com.example.demo.repository.BookingAssignmentRepository;
import com.example.demo.repository.BookingRepository;
import com.example.demo.repository.HelperRepository;
import com.example.demo.utils.DistanceUtils;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class BookingAssignmentService {

    private static final Logger logger = LoggerFactory.getLogger(BookingAssignmentService.class);

    @Autowired
    private HelperRepository helperRepository;

    @Autowired
    private BookingAssignmentRepository assignmentRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Value("${assignment.max-helpers:3}")
    private int maxHelpersToAssign;

    private static final double INITIAL_RANGE_KM = 3.0;
    private static final double EXPANDED_RANGE_KM = 5.0;
    private static final double MAX_DISTANCE_KM = 15.0;
    private static final int AVG_SPEED_KMPH = 40;
    private static final long MAX_ETA_HOURS = 1;

    // -------------------- HelperArrival Wrapper --------------------
    private static class HelperArrival {
        Helper helper;
        LocalDateTime eta;
        double distance;

        HelperArrival(Helper helper, LocalDateTime eta, double distance) {
            this.helper = helper;
            this.eta = eta;
            this.distance = distance;
        }
    }

    // -------------------- Compute ETA --------------------
    private LocalDateTime computeEta(Helper helper, Booking booking) {
        LocalDateTime availableAt;
        double originLat, originLon;

        // Check if helper is ON_DUTY with an active assignment
        BookingAssignment currentAssignment = assignmentRepository.findByHelperAndAssignmentStatus(
                helper, AssignmentStatus.ACCEPTED).orElse(null);

        if (currentAssignment != null) {
            // Helper is ON_DUTY
            Booking currentBooking = currentAssignment.getBooking();
            if (currentBooking.getCheckinTime() != null && currentBooking.getExpectedtimetofinish() != null) {
                // Use check-in time + expectedtimetofinish (duration) to compute end time
                LocalTime duration = currentBooking.getExpectedtimetofinish();
                long hours = duration.getHour();
                long minutes = duration.getMinute();
                availableAt = currentBooking.getCheckinTime().plusHours(hours).plusMinutes(minutes);
                originLat = currentBooking.getLatitude();
                originLon = currentBooking.getLongitude();
            } else if (currentBooking.getExpectedEndTime() != null) {
                // Fallback to expectedEndTime if available
                availableAt = currentBooking.getExpectedEndTime();
                originLat = currentBooking.getLatitude();
                originLon = currentBooking.getLongitude();
            } else {
                // Fallback: assume 30 minutes if no end time or duration
                availableAt = LocalDateTime.now().plusMinutes(30);
                originLat = currentBooking.getLatitude();
                originLon = currentBooking.getLongitude();
            }
        } else {
            // Helper is AVAILABLE, check last completed booking for location
            Booking lastCompletedBooking = bookingRepository.findTopByHelperIdAndAssignmentStatusOrderByCheckoutTimeDesc(
                    helper.getId(), AssignmentStatus.COMPLETED).orElse(null);

            if (lastCompletedBooking != null && lastCompletedBooking.getCheckoutTime() != null) {
                availableAt = LocalDateTime.now(); // Available immediately
                originLat = lastCompletedBooking.getLatitude();
                originLon = lastCompletedBooking.getLongitude();
            } else {
                // No previous bookings, use helper's current location
                availableAt = LocalDateTime.now();
                originLat = helper.getLatitude();
                originLon = helper.getLongitude();
            }
        }

        // Calculate travel time to the new booking
        int travelMinutes = DistanceUtils.estimateTravelTimeMinutes(
                originLat, originLon,
                booking.getLatitude(), booking.getLongitude(),
                AVG_SPEED_KMPH
        );

        // Ensure minimum 1 minute travel time if locations differ
        if (travelMinutes == 0 && (originLat != booking.getLatitude() || originLon != booking.getLongitude())) {
            travelMinutes = 1;
        }

        // Calculate ETA
        LocalDateTime eta = availableAt.plusMinutes(travelMinutes);

        // Ensure ETA is not in the past
        if (eta.isBefore(LocalDateTime.now())) {
            eta = LocalDateTime.now().plusMinutes(travelMinutes);
        }

        return eta;
    }

    // -------------------- Sort Helpers by ETA then Distance --------------------
    private List<HelperArrival> sortHelpers(List<HelperArrival> helpers) {
        return helpers.stream()
                .sorted(Comparator.comparing((HelperArrival h) -> h.eta)
                        .thenComparingDouble(h -> h.distance))
                .collect(Collectors.toList());
    }

    // -------------------- Assign Helpers within Range --------------------
    private List<HelperArrival> assignHelpersWithinRange(Booking booking, List<HelperArrival> allHelpers, double rangeKm) {
        List<HelperArrival> inRange = allHelpers.stream()
                .filter(h -> h.distance <= rangeKm)
                .filter(h -> {
                    long hoursToEta = ChronoUnit.HOURS.between(LocalDateTime.now(), h.eta);
                    return h.helper.getStatus() == HelperStatus.AVAILABLE || hoursToEta <= MAX_ETA_HOURS;
                })
                .collect(Collectors.toList());

        inRange = sortHelpers(inRange).stream()
                .limit(maxHelpersToAssign)
                .collect(Collectors.toList());

        for (HelperArrival h : inRange) {
            boolean alreadyAssigned = assignmentRepository.existsByBookingIdAndHelperId(
                    booking.getId(), h.helper.getId());
            if (!alreadyAssigned) {
                BookingAssignment assignment = new BookingAssignment();
                assignment.setBooking(booking);
                assignment.setHelper(h.helper);
                assignment.setAssignmentStatus(AssignmentStatus.PENDING);
                assignment.setEta(h.eta);
                assignmentRepository.save(assignment);
                logger.info("Assigned helper {} (ETA: {}, Distance: {} km) to booking {}", 
                    h.helper.getName(), h.eta, h.distance, booking.getId());
            } else {
                logger.debug("Skipped helper {} for booking {}: already assigned", 
                    h.helper.getName(), booking.getId());
            }
        }

        if (inRange.isEmpty()) {
            logger.warn("No helpers assigned within {} km for booking {}", rangeKm, booking.getId());
        }

        return inRange;
    }

    // -------------------- Main Booking Assignment Logic --------------------
    public Booking createAndAssignBooking(Booking booking) {
        Booking savedBooking = bookingRepository.save(booking);
        logger.info("Created booking {} at ({}, {})", 
            savedBooking.getId(), savedBooking.getLatitude(), savedBooking.getLongitude());

        List<Helper> helpers = helperRepository.findByWorkType(booking.getWorkType());

        List<HelperArrival> helperArrivals = helpers.stream()
                .filter(h -> !assignmentRepository.existsByBookingIdAndHelperId(savedBooking.getId(), h.getId()))
                .map(helper -> {
                    double distance = DistanceUtils.calculateDistanceKm(
                            booking.getLatitude(), booking.getLongitude(),
                            helper.getLatitude(), helper.getLongitude()
                    );
                    if (distance > MAX_DISTANCE_KM) {
                        logger.debug("Excluded helper {}: distance {} km exceeds max {} km", 
                            helper.getName(), distance, MAX_DISTANCE_KM);
                        return null;
                    }
                    LocalDateTime eta = computeEta(helper, savedBooking);
                    return new HelperArrival(helper, eta, distance);
                })
                .filter(ha -> ha != null)
                .collect(Collectors.toList());

        helperArrivals = sortHelpers(helperArrivals);

        List<HelperArrival> assigned = assignHelpersWithinRange(savedBooking, helperArrivals, INITIAL_RANGE_KM);
        if (assigned.isEmpty()) {
            assigned = assignHelpersWithinRange(savedBooking, helperArrivals, EXPANDED_RANGE_KM);
        }
        if (assigned.isEmpty()) {
            assigned = assignHelpersWithinRange(savedBooking, helperArrivals, MAX_DISTANCE_KM);
        }

        if (assigned.isEmpty()) {
            logger.error("No eligible helpers found for booking {}", savedBooking.getId());
        } else {
            logger.info("Assigned {} helpers to booking {}", assigned.size(), savedBooking.getId());
        }

        return savedBooking;
    }

    // -------------------- Accept Booking --------------------
    public void acceptBooking(Long assignmentId) {
        BookingAssignment acceptedAssignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));

        acceptedAssignment.setAssignmentStatus(AssignmentStatus.ACCEPTED);

        Helper helper = acceptedAssignment.getHelper();
        helper.setStatus(HelperStatus.ON_DUTY);
        helperRepository.save(helper);

        Booking booking = acceptedAssignment.getBooking();
        booking.setCheckinTime(LocalDateTime.now());
        booking.setAssignmentStatus(AssignmentStatus.IN_PROGRESS);
        bookingRepository.save(booking);

        assignmentRepository.save(acceptedAssignment);
        logger.info("Helper {} accepted booking {}", helper.getName(), booking.getId());

        List<BookingAssignment> others = assignmentRepository.findByBookingAndAssignmentStatus(
                booking, AssignmentStatus.PENDING);
        for (BookingAssignment a : others) {
            if (!a.getId().equals(assignmentId)) {
                a.setAssignmentStatus(AssignmentStatus.REJECTED);
                assignmentRepository.save(a);
                logger.debug("Rejected assignment for helper {} for booking {}", 
                    a.getHelper().getName(), booking.getId());
            }
        }
    }

    // -------------------- Complete Booking --------------------

    public void completeBooking(Long assignmentId) {
        BookingAssignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));

        assignment.setAssignmentStatus(AssignmentStatus.COMPLETED);
        assignment.getHelper().setStatus(HelperStatus.AVAILABLE);
        assignment.getBooking().setCheckoutTime(LocalDateTime.now());
        assignmentRepository.save(assignment);
        logger.info("Helper {} completed booking {}", 
            assignment.getHelper().getName(), assignment.getBooking().getId());
    }
    // -------------------- Reject Booking --------------------
    private void assignNextEligibleHelpers(Booking booking) {
        List<Helper> helpers = helperRepository.findByWorkType(booking.getWorkType());

        List<HelperArrival> eligibleHelpers = helpers.stream()
                .filter(h -> !assignmentRepository.existsByBookingIdAndHelperId(booking.getId(), h.getId()))
                .map(h -> {
                    double distance = DistanceUtils.calculateDistanceKm(
                            booking.getLatitude(), booking.getLongitude(),
                            h.getLatitude(), h.getLongitude()
                    );
                    if (distance > MAX_DISTANCE_KM) {
                        logger.debug("Excluded helper {}: distance {} km exceeds max {} km", 
                            h.getName(), distance, MAX_DISTANCE_KM);
                        return null;
                    }
                    LocalDateTime eta = computeEta(h, booking);
                    return new HelperArrival(h, eta, distance);
                })
                .filter(ha -> ha != null)
                .filter(h -> {
                    long hoursToEta = ChronoUnit.HOURS.between(LocalDateTime.now(), h.eta);
                    return h.helper.getStatus() == HelperStatus.AVAILABLE || hoursToEta <= MAX_ETA_HOURS;
                })
                .sorted(Comparator.comparing((HelperArrival h) -> h.eta)
                        .thenComparingDouble(h -> h.distance))
                .limit(maxHelpersToAssign)
                .collect(Collectors.toList());

        for (HelperArrival h : eligibleHelpers) {
            BookingAssignment assignment = new BookingAssignment();
            assignment.setBooking(booking);
            assignment.setHelper(h.helper);
            assignment.setAssignmentStatus(AssignmentStatus.PENDING);
            assignment.setEta(h.eta);
            assignmentRepository.save(assignment);
            logger.info("Reassigned helper {} (ETA: {}, Distance: {} km) to booking {}", 
                h.helper.getName(), h.eta, h.distance, booking.getId());
        }

        if (eligibleHelpers.isEmpty()) {
            logger.error("No eligible helpers found for reassignment to booking {}", booking.getId());
        }
    }
    
    public List<BookingAssignment> getPendingAssignments() {
        return assignmentRepository.findByAssignmentStatus(AssignmentStatus.PENDING);
    }
    
    
  public List<BookingAssignment> getAssignmentsByBooking(Long bookingId) {
  return assignmentRepository.findByBookingId(bookingId);
}

}


//package com.example.demo.service;
//
//import java.time.LocalDateTime;
//import java.util.Comparator;
//import java.util.List;
//import java.util.stream.Collectors;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.example.demo.model.AssignmentStatus;
//import com.example.demo.model.Booking;
//import com.example.demo.model.BookingAssignment;
//import com.example.demo.model.Helper;
//import com.example.demo.model.HelperStatus;
//import com.example.demo.repository.BookingAssignmentRepository;
//import com.example.demo.repository.BookingRepository;
//import com.example.demo.repository.HelperRepository;
//import com.example.demo.utils.DistanceUtils;
//
//import jakarta.transaction.Transactional;
//
//@Service
//@Transactional
//public class BookingAssignmentService {
//
//    @Autowired
//    private HelperRepository helperRepository;
//
//    @Autowired
//    private BookingAssignmentRepository assignmentRepository;
//
//    @Autowired
//    private BookingRepository bookingRepository;
//    
//    private static final double INITIAL_RANGE_KM = 3.0;
//    private static final double EXPANDED_RANGE_KM = 5.0;
//    private static final double MAX_DISTANCE_KM = 15.0; 
//    private static final int AVG_SPEED_KMPH = 40;
// // -------------------- Compute Arrival --------------------
//    private LocalDateTime computeArrivalTime(Helper helper, Booking newBooking) {
//        Booking lastBooking = bookingRepository.findTopByHelperIdOrderByCheckoutTimeDesc(helper.getId())
//                .orElse(null);
//
//        LocalDateTime availableAt;
//        double originLat, originLon;
//
//        if (lastBooking != null) {
//            if (lastBooking.getExpectedEndTime() != null) {
//                // Helper is ON_DUTY → busy until expectedEndTime
//                availableAt = lastBooking.getExpectedEndTime();
//                originLat = lastBooking.getLatitude();
//                originLon = lastBooking.getLongitude();
//                System.out.println("⏳ " + helper.getName() + " is ON_DUTY. Expected finish at: " + availableAt +
//                        " | Origin=(" + originLat + "," + originLon + ")");
//            } else if (lastBooking.getCheckoutTime() != null) {
//                // Finished → free from checkout time
//                availableAt = lastBooking.getCheckoutTime();
//                originLat = lastBooking.getLatitude();
//                originLon = lastBooking.getLongitude();
//                System.out.println("✅ " + helper.getName() + " finished last booking at: " + availableAt +
//                        " | Origin=(" + originLat + "," + originLon + ")");
//            } else {
//                // No timing info → treat as free now
//                availableAt = LocalDateTime.now();
//                originLat = helper.getLatitude();
//                originLon = helper.getLongitude();
//                System.out.println("⚠️ " + helper.getName() + " no end/checkout → FREE now | Origin=(" +
//                        originLat + "," + originLon + ")");
//            }
//        } else {
//            // No previous bookings
//            availableAt = LocalDateTime.now();
//            originLat = helper.getLatitude();
//            originLon = helper.getLongitude();
//            System.out.println("✅ " + helper.getName() + " has no past bookings → FREE now | Origin=(" +
//                    originLat + "," + originLon + ")");
//        }
//
//        // Travel time
//        int travelMinutes = DistanceUtils.estimateTravelTimeMinutes(
//                originLat, originLon,
//                newBooking.getLatitude(), newBooking.getLongitude(),
//                AVG_SPEED_KMPH
//        );
//
//        if (travelMinutes == 0 && (originLat != newBooking.getLatitude() || originLon != newBooking.getLongitude())) {
//            travelMinutes = 1; // force at least 1 min if locations differ
//        }
//
//        // ETA = finish/free time + travel
//        LocalDateTime eta = availableAt.plusMinutes(travelMinutes);
//
//        // Normalize past ETAs
//        if (eta.isBefore(LocalDateTime.now())) {
//            eta = LocalDateTime.now().plusMinutes(travelMinutes);
//        }
//
//        // 🛠 Debugging
//        System.out.println("🚗 " + helper.getName() +
//                " | Status=" + helper.getStatus() +
//                " | TravelTime=" + travelMinutes + " mins" +
//                " | AvailableAt=" + availableAt +
//                " | FinalETA=" + eta);
//
//        return eta;
//    }
//
//    // -------------------- Assign Helpers Within Range --------------------
//    private List<HelperArrival> assignHelpersWithinRange(Booking booking, List<HelperArrival> helperArrivals, double rangeKm) {
//        System.out.println("\n🔍 Checking helpers within " + rangeKm + " km...");
//
//        // Filter helpers within the distance range
//        List<HelperArrival> inRange = helperArrivals.stream()
//                .filter(h -> {
//                    boolean inRangeCheck = h.distance <= rangeKm;
//                    if (!inRangeCheck) {
//                        System.out.println("⏩ Skipping " + h.helper.getName() +
//                                " | Distance=" + String.format("%.2f", h.distance) +
//                                " km > " + rangeKm + " km");
//                    }
//                    return inRangeCheck;
//                })
//                .collect(Collectors.toList());
//
//        System.out.println("✅ Helpers in range (" + rangeKm + " km): " +
//                inRange.stream().map(h -> h.helper.getName()).toList());
//
//        // ✅ Sort helpers by ETA then distance
//        inRange = sortHelpers(inRange).stream()
//                .limit(3) // adjust max per booking
//                .collect(Collectors.toList());
//
//        System.out.println("📊 Sorted in-range helpers by ETA:");
//        inRange.forEach(h -> System.out.println("   -> " + h.helper.getName() +
//                " | ETA=" + h.arrivalTime +
//                " | Distance=" + String.format("%.2f", h.distance) + " km"));
//
//        // Assign each helper
//        for (HelperArrival h : inRange) {
//            // Skip if already assigned
//            if (assignmentRepository.existsByBookingIdAndHelperId(booking.getId(), h.helper.getId())) {
//                System.out.println("⚠️ Skipping " + h.helper.getName() + " (already assigned to booking " + booking.getId() + ")");
//                continue;
//            }
//
//            BookingAssignment assignment = new BookingAssignment();
//            assignment.setBooking(booking);
//            assignment.setHelper(h.helper);
//            assignment.setAssignmentStatus(AssignmentStatus.PENDING);
//            assignmentRepository.save(assignment);
//
//            System.out.println("✅ Assigned helper: " + h.helper.getName() +
//                    " | ETA=" + h.arrivalTime +
//                    " | Distance=" + String.format("%.2f", h.distance) + " km" +
//                    " | Range=" + rangeKm + " km");
//
//            if (h.helper.getStatus() == HelperStatus.AVAILABLE) {
//                System.out.println("🔄 Updating " + h.helper.getName() + " status AVAILABLE → ON_DUTY");
//                h.helper.setStatus(HelperStatus.ON_DUTY);
//                helperRepository.save(h.helper);
//            } else {
//                System.out.println("ℹ️ " + h.helper.getName() + " already ON_DUTY, keeping status");
//            }
//        }
//
//        if (inRange.isEmpty()) {
//            System.out.println("⚠️ No helpers found within " + rangeKm + " km");
//        }
//
//        return inRange;
//    }
//
//    // -------------------- Sort Helpers --------------------
//    private List<HelperArrival> sortHelpers(List<HelperArrival> arrivals) {
//        System.out.println("🔧 Sorting helpers by ETA, then distance...");
//        return arrivals.stream()
//                .sorted((h1, h2) -> {
//                    int cmp = h1.arrivalTime.compareTo(h2.arrivalTime);
//                    if (cmp == 0) {
//                        return Double.compare(h1.distance, h2.distance);
//                    }
//                    return cmp;
//                })
//                .collect(Collectors.toList());
//    }
//
//    // -------------------- Booking Creation --------------------
//    public Booking createAndAssignBooking(Booking booking) {
//        Booking savedBooking = bookingRepository.save(booking);
//        System.out.println("\n📌 New booking created | ID=" + savedBooking.getId() +
//                " | Location=(" + booking.getLatitude() + "," + booking.getLongitude() + ")");
//
//        // 1. Fetch all helpers for the work type
//        List<Helper> allHelpers = helperRepository.findByWorkType(booking.getWorkType());
//        System.out.println("🔎 Found " + allHelpers.size() + " helpers for workType=" + booking.getWorkType().getName());
//
//        // 2. Compute ETA for each helper
//        System.out.println("\n--- Helper ETA Calculations ---");
//        List<HelperArrival> helperArrivals = allHelpers.stream()
//                .map(helper -> {
//                    LocalDateTime eta = computeArrivalTime(helper, savedBooking); // availability + travel time
//                    double distance = DistanceUtils.calculateDistanceKm(
//                            booking.getLatitude(), booking.getLongitude(),
//                            helper.getLatitude(), helper.getLongitude()
//                    );
//
//                    System.out.println("📍 Helper=" + helper.getName() +
//                            " | Status=" + helper.getStatus() +
//                            " | Distance=" + String.format("%.2f", distance) + " km" +
//                            " | Final ETA=" + eta);
//
//                    return new HelperArrival(helper, eta, distance);
//                })
//                .sorted(Comparator.comparing(h -> h.arrivalTime)) // ✅ sort by ETA (earliest first)
//                .collect(Collectors.toList());
//
//        System.out.println("\n✅ Sorted helpers by ETA:");
//        helperArrivals.forEach(h ->
//                System.out.println("   -> " + h.helper.getName() +
//                        " | ETA=" + h.arrivalTime +
//                        " | Distance=" + String.format("%.2f", h.distance) + " km"));
//
//        // 3. Assign helpers (tiered distance check but sorted by ETA)
//        System.out.println("\n--- Assigning Helpers ---");
//        List<HelperArrival> assignedHelpers = assignHelpersWithinRange(savedBooking, helperArrivals, INITIAL_RANGE_KM);
//
//        if (assignedHelpers.isEmpty()) {
//            System.out.println("⚠️ No assignment in INITIAL_RANGE_KM=" + INITIAL_RANGE_KM + " km. Expanding...");
//            assignedHelpers = assignHelpersWithinRange(savedBooking, helperArrivals, EXPANDED_RANGE_KM);
//        }
//        if (assignedHelpers.isEmpty()) {
//            System.out.println("⚠️ No assignment in EXPANDED_RANGE_KM=" + EXPANDED_RANGE_KM + " km. Expanding...");
//            assignedHelpers = assignHelpersWithinRange(savedBooking, helperArrivals, MAX_DISTANCE_KM);
//        }
//        if (assignedHelpers.isEmpty()) {
//            System.out.println("❌ No helpers found even within MAX_DISTANCE_KM=" + MAX_DISTANCE_KM + " km");
//        } else {
//            System.out.println("🎯 Assigned helpers for booking=" + savedBooking.getId() +
//                    " -> " + assignedHelpers.stream().map(h -> h.helper.getName()).toList());
//        }
//
//        return savedBooking;
//    }
//
//
//    // -------------------- HelperArrival Wrapper --------------------
//    private static class HelperArrival {
//        Helper helper;
//        LocalDateTime arrivalTime;
//        double distance;
//
//        HelperArrival(Helper helper, LocalDateTime arrivalTime, double distance) {
//            this.helper = helper;
//            this.arrivalTime = arrivalTime;
//            this.distance = distance;
//        }
//    }
//
//    private List<Helper> filterHelpersByDistance(List<Helper> helpers, double lat, double lon, double maxDistanceKm) {
//        return helpers.stream()
//                .peek(h -> {
//                    double distance = DistanceUtils.calculateDistanceKm(lat, lon, h.getLatitude(), h.getLongitude());
//                    System.out.println("DEBUG: Filtering -> Helper: " + h.getName() + 
//                                       " | Distance: " + distance + " km | Max allowed: " + maxDistanceKm);
//                })
//                .filter(h -> DistanceUtils.calculateDistanceKm(lat, lon, h.getLatitude(), h.getLongitude()) <= maxDistanceKm)
//                .collect(Collectors.toList());
//    }
//
//
//
//    public void acceptBooking(Long assignmentId) {
//        BookingAssignment acceptedassignment = assignmentRepository.findById(assignmentId)
//                .orElseThrow(() -> new RuntimeException("Assignment not found"));
//
//        acceptedassignment.setAssignmentStatus(AssignmentStatus.ACCEPTED);
//        
//        List<Helper> helpers = helperRepository.findByWorkTypeAndStatus(acceptedassignment.getBooking().getWorkType(),
//              HelperStatus.AVAILABLE);
//        Helper helper = helpers.get(0);
//        helper.setStatus(HelperStatus.ON_DUTY);
//        acceptedassignment.setHelper(helper);
//        //acceptedassignment.getHelper().setStatus(HelperStatus.ON_DUTY);
//        assignmentRepository.save(acceptedassignment);
//        
//        List<BookingAssignment> otherAssignments = assignmentRepository
//                .findByBookingAndAssignmentStatus(acceptedassignment.getBooking(), AssignmentStatus.PENDING);
//        
//        for (BookingAssignment assignment : otherAssignments) {
//            if (!assignment.getId().equals(assignmentId)) {
//            	assignment.setAssignmentStatus(AssignmentStatus.REJECTED);
//            }
//        	assignmentRepository.save(assignment);
//        }
//    }
//
//    public void completeBooking(Long assignmentId) {
//        BookingAssignment assignment = assignmentRepository.findById(assignmentId)
//                .orElseThrow(() -> new RuntimeException("Assignment not found"));
//
//        assignment.setAssignmentStatus(AssignmentStatus.COMPLETED);
//        assignment.getHelper().setStatus(HelperStatus.AVAILABLE);
//        assignmentRepository.save(assignment);
//    }
//
//    public void rejectBooking(Long assignmentId) {
//        BookingAssignment assignment = assignmentRepository.findById(assignmentId)
//                .orElseThrow(() -> new RuntimeException("Assignment not found"));
//
//        assignment.setAssignmentStatus(AssignmentStatus.REJECTED);
//        assignmentRepository.save(assignment);
//        }
//    public List<BookingAssignment> getPendingAssignments() {
//        return assignmentRepository.findByAssignmentStatus(AssignmentStatus.PENDING);
//    }
//
//    
//    public List<BookingAssignment> getAssignmentsByBooking(Long bookingId) {
//        return assignmentRepository.findByBookingId(bookingId);
//    }
//    
//}
