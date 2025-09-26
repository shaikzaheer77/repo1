package com.example.demo.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.BookingRequest;
import com.example.demo.DTO.BookingStatusResponse;
import com.example.demo.DTO.HelperEtaResponse;
import com.example.demo.DTO.IncomeSummaryDTO;
import com.example.demo.model.AssignmentStatus;
import com.example.demo.model.Booking;
import com.example.demo.model.BookingAssignment;
import com.example.demo.model.BookingStatus;
import com.example.demo.model.Helper;
import com.example.demo.model.HelperStatus;
import com.example.demo.model.User;
import com.example.demo.model.WorkType;
import com.example.demo.repository.BookingAssignmentRepository;
import com.example.demo.repository.BookingRepository;
import com.example.demo.repository.HelperRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.WorkTypeRepository;
import com.example.demo.utils.DistanceUtils;

import jakarta.transaction.Transactional;

@Service
public class BookingService {

    @Autowired
    private WorkTypeRepository workTypeRepository;
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private HelperRepository helperRepository;
    
    @Autowired
    private BookingAssignmentRepository bookingassignrepository;

    @Autowired
    private BookingAssignmentService bookingAssignmentService;
    
    @Autowired
    private UserRepository userRepository;
    
    
    private static final double MAX_DISTANCE_KM = 5.0; 
    private static final double INITIAL_RANGE_KM = 3.0;
    private static final double EXPANDED_RANGE_KM = 5.0;
   

    public Booking saveBooking(BookingRequest request, String userEmail) {
        WorkType workType = workTypeRepository.findByName(request.getWorkType());

        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (workType == null) {
            throw new RuntimeException("Invalid work type: " + request.getWorkType());
        }

        Booking booking = new Booking();
        booking.setLocation(request.getLocation());
        booking.setLatitude(request.getLatitude());
        booking.setLongitude(request.getLongitude());
        booking.setWorkType(workType);
        booking.setUser(user);
        booking.setWorkDescription(request.getWorkDescription());

        return bookingAssignmentService.createAndAssignBooking(booking);
    }

                          // Avail Helpers
    
    public List<Helper> availhelpers(Long assignmentId) {
        BookingAssignment assignment = bookingassignrepository.findById(assignmentId)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));

        double bookingLat = assignment.getBooking().getLatitude();
        double bookingLon = assignment.getBooking().getLongitude();

        List<Helper> freeHelpers = helperRepository.findByWorkTypeAndStatus(
                assignment.getBooking().getWorkType(),
                HelperStatus.AVAILABLE);

        List<Booking> ongoing = bookingRepository.findByAssignmentStatus(AssignmentStatus.ACCEPTED);

        List<Helper> soonFree = ongoing.stream()
                .filter(b -> b.getWorkType().equals(assignment.getBooking().getWorkType()))
                .filter(b -> b.getExpectedEndTime() != null &&
                             b.getExpectedEndTime().isBefore(LocalDateTime.now().plusMinutes(30)))
                .map(Booking::getHelper)
                .collect(Collectors.toList());

        
        freeHelpers.addAll(soonFree);

        List<Helper> nearbyHelpers = freeHelpers.stream()
                .filter(h -> DistanceUtils.calculateDistanceKm(
                        bookingLat, bookingLon,
                        h.getLatitude(), h.getLongitude()) <= INITIAL_RANGE_KM)
                .collect(Collectors.toList());

        if (nearbyHelpers.isEmpty()) {
            System.out.println("DEBUG: No helpers within " + INITIAL_RANGE_KM + " km. Expanding to " + EXPANDED_RANGE_KM + " km...");
            nearbyHelpers = freeHelpers.stream()
                    .filter(h -> DistanceUtils.calculateDistanceKm(
                            bookingLat, bookingLon,
                            h.getLatitude(), h.getLongitude()) <= EXPANDED_RANGE_KM)
                    .collect(Collectors.toList());
        }

        System.out.println("DEBUG: Nearby helpers after tiered search: " + nearbyHelpers.size());
        nearbyHelpers.forEach(h -> System.out.println("DEBUG: Eligible Helper -> " + h.getName() + 
                " (" + h.getLatitude() + ", " + h.getLongitude() + ")"));

        return nearbyHelpers;
    }

                                   //CALCULATE ARRIVAL TIME
    
    private LocalDateTime calculateEta(Helper helper, double destLat, double destLon) {
        Booking lastBooking = bookingRepository.findTopByHelperIdOrderByCheckoutTimeDesc(helper.getId())
                .orElse(null);

        LocalDateTime availableAt;
        double originLat, originLon;

        if (lastBooking != null) {
            if (lastBooking.getCheckoutTime() != null) {
                availableAt = lastBooking.getCheckoutTime();
            } else if (lastBooking.getExpectedEndTime() != null) {
                availableAt = lastBooking.getExpectedEndTime();
            } else {
                availableAt = LocalDateTime.now();
            }
            originLat = lastBooking.getLatitude();
            originLon = lastBooking.getLongitude();
        } else {
            availableAt = LocalDateTime.now();
            originLat = helper.getLatitude();
            originLon = helper.getLongitude();
        }

        int travelMinutes = DistanceUtils.estimateTravelTimeMinutes(originLat, originLon, destLat, destLon, 40);

        return availableAt.plusMinutes(travelMinutes);
    }
                           
                                      //ACCEPT BOOKING
    
    public void acceptBookingByBookingId(Long bookingId, Long helperId, Double charges, LocalTime expectedtimetofinish) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("❌ Booking not found"));

        Helper helper = helperRepository.findById(helperId)
                .orElseThrow(() -> new RuntimeException("❌ Helper not found"));

        List<BookingAssignment> assignments = bookingassignrepository.findByBookingId(bookingId);

        BookingAssignment acceptedAssignment = null;

        System.out.println("🔎 Processing bookingId=" + bookingId + " | helperId=" + helperId);

        for (BookingAssignment assignment : assignments) {
            if (assignment.getHelper() != null && assignment.getHelper().getId().equals(helperId)) {
                assignment.setAssignmentStatus(AssignmentStatus.ACCEPTED);
                acceptedAssignment = assignment;
                System.out.println("✅ Assignment ACCEPTED by helper: " + helper.getName());
            } else {
                assignment.setAssignmentStatus(AssignmentStatus.REJECTED);
                System.out.println("❌ Assignment REJECTED for helper: " +
                                   (assignment.getHelper() != null ? assignment.getHelper().getName() : "UNKNOWN"));
            }
            bookingassignrepository.save(assignment);
        }

        booking.setAssignmentStatus(AssignmentStatus.ACCEPTED);
        booking.setHelper(helper);
        booking.setAssignedHelper(helper.getName());
        booking.setContact(helper.getContact());
        booking.setCharges(charges);
        booking.setExpectedtimetofinish(expectedtimetofinish);

        System.out.println("💰 Charges set: " + charges);
        System.out.println("⏳ Expected time to finish: " + expectedtimetofinish);

        helper.setStatus(HelperStatus.ON_DUTY);
        helperRepository.save(helper);
        System.out.println("👷 Helper " + helper.getName() + " status updated to ON_DUTY");

        booking.setCheckinTime(LocalDateTime.now());
        booking.setExpectedEndTime(LocalDateTime.now().plusMinutes(30));

        bookingRepository.save(booking);
        System.out.println("📌 Booking " + bookingId + " successfully accepted by " + helper.getName());
    }

                                  
                                      //COMPLETE BOOKING
    
    public void completeBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setAssignmentStatus(AssignmentStatus.COMPLETED);
        booking.setCheckoutTime(LocalDateTime.now());
        
//        booking.setCheckoutTime(bookings.getCheckoutTime());
//        
//        System.out.println("CheckOut Time :" + bookings.getCheckoutTime());
        
        booking.setBookingStatus(BookingStatus.COMPLETED);

        Helper helper = booking.getHelper();
        helper.setStatus(HelperStatus.AVAILABLE);
        helperRepository.save(helper);

        bookingRepository.save(booking);
    }

                           // REJECT BOOKING
    
    public void rejectBooking(Long bookingId, Long helperId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        Optional<BookingAssignment> assignmentOpt = bookingassignrepository.findByBookingIdAndHelperId(bookingId, helperId);
        if (assignmentOpt.isPresent()) {
            BookingAssignment assignment = assignmentOpt.get();
            assignment.setAssignmentStatus(AssignmentStatus.REJECTED);
            bookingassignrepository.save(assignment);
            System.out.println("⚠️ Helper " + assignment.getHelper().getName() + " rejected booking " + bookingId);
        }

        boolean pendingExists = bookingassignrepository
                .existsByBookingIdAndAssignmentStatus(bookingId, AssignmentStatus.PENDING);

        if (!pendingExists) {
            System.out.println("🔎 No PENDING helpers left, trying next radius...");
            assignNextEligibleHelpers(booking);
        } else {
            System.out.println("ℹ️ Pending helpers still exist, no need to expand radius yet.");
        }
    }

    private void assignNextEligibleHelpers(Booking booking) {
        List<Helper> availableHelpers = helperRepository.findByWorkType(booking.getWorkType());

        List<Helper> eligibleHelpers = availableHelpers.stream()
                .filter(h -> {
                    double distance = DistanceUtils.calculateDistanceKm(
                            h.getLatitude(), h.getLongitude(),
                            booking.getLatitude(), booking.getLongitude()
                    );
                    return distance <= MAX_DISTANCE_KM; 
                })
                .filter(h -> !bookingassignrepository
                        .existsByBookingAndHelperAndAssignmentStatus(
                                booking, h, AssignmentStatus.PENDING))
                .map(h -> {
                    LocalDateTime eta = calculateEta(h, booking.getLatitude(), booking.getLongitude());
                    return new Object() { Helper helper = h; LocalDateTime etaTime = eta; };
                })
                .sorted(Comparator.comparing(o -> o.etaTime)) 
                .limit(3)
                .map(o -> o.helper)
                .collect(Collectors.toList());

        for (Helper helper : eligibleHelpers) {
            BookingAssignment assignment = new BookingAssignment();
            assignment.setBooking(booking);
            assignment.setHelper(helper);
            assignment.setAssignmentStatus(AssignmentStatus.PENDING);
            bookingassignrepository.save(assignment);

            System.out.println("🔄 Assigned helper " + helper.getName() +
                    " with ETA " + calculateEta(helper,
                            booking.getLatitude(), booking.getLongitude()));
        }
    }

                      //CANCEL BOOKING
    
    public void cancelBooking(Long bookingId) {
    	Booking booking = bookingRepository.findById(bookingId).orElseThrow(() -> new RuntimeException("Booking not found)")); 
    	
        List<BookingAssignment> assignments = bookingassignrepository.findByBookingId(bookingId);
        
        for(BookingAssignment assignment :assignments) {
        	
        	if(assignment.getAssignmentStatus() == AssignmentStatus.ACCEPTED) {
        		
        		Helper helper = assignment.getHelper();
        		helper.setStatus(HelperStatus.AVAILABLE);
        		helperRepository.save(helper);
        	}
        	
        	assignment.setAssignmentStatus(AssignmentStatus.CANCELLED);
        	bookingassignrepository.save(assignment);
        }
    	
        bookingRepository.save(booking);
    }
    

    
    public List<Booking> getBookingsByUser(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return bookingRepository.findByUser(user);
    }

    
    public String getBookingStatus(Long bookingId) {
    	
        List<BookingAssignment> assignments = bookingassignrepository.findByBookingId(bookingId);
        if (assignments.isEmpty()) {
            return "No Assignments";
        }
        
        boolean anyAccepted = assignments.stream()
                            .anyMatch(a -> a.getAssignmentStatus() == AssignmentStatus.ACCEPTED);
        if (anyAccepted) return "Accepted";

        boolean allCancelled = assignments.stream()
                            .allMatch(a -> a.getAssignmentStatus() == AssignmentStatus.CANCELLED);
        if (allCancelled) return "Cancelled";

        boolean allPending = assignments.stream()
                            .allMatch(a -> a.getAssignmentStatus() == AssignmentStatus.PENDING);
        if (allPending) return "Pending";

        return "In Progress"; 
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id).orElse(null);
    }

    public BookingStatusResponse getBookingStatusWithHelper(Long bookingId) {
        List<BookingAssignment> assignments = bookingassignrepository.findByBookingId(bookingId);

        AssignmentStatus status = AssignmentStatus.PENDING; 
        
        Helper helper = null;

        for (BookingAssignment assignment : assignments) {
            AssignmentStatus currentStatus = assignment.getAssignmentStatus();

            if (currentStatus == AssignmentStatus.COMPLETED) {
                return new BookingStatusResponse(AssignmentStatus.COMPLETED, assignment.getHelper(), bookingId);
            }
            if (currentStatus == AssignmentStatus.ACCEPTED) {
                status = AssignmentStatus.ACCEPTED;
                helper = assignment.getHelper();
            }
        }
        return new BookingStatusResponse(status, helper, bookingId);
    }


    public IncomeSummaryDTO getHelperIncomeSummary(Long helperId) {
        LocalDate today = LocalDate.now();

        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(LocalTime.MAX);

        LocalDate startOfWeekDate = today.with(DayOfWeek.MONDAY);
        LocalDate endOfWeekDate = today.with(DayOfWeek.SUNDAY);
        LocalDateTime startOfWeek = startOfWeekDate.atStartOfDay();
        LocalDateTime endOfWeek = endOfWeekDate.atTime(LocalTime.MAX);

        LocalDate startOfMonthDate = today.withDayOfMonth(1);
        LocalDate endOfMonthDate = today.withDayOfMonth(today.lengthOfMonth());
        LocalDateTime startOfMonth = startOfMonthDate.atStartOfDay();
        LocalDateTime endOfMonth = endOfMonthDate.atTime(LocalTime.MAX);

        Double todayIncome = bookingRepository.getTodayIncomeByHelper(helperId, startOfDay, endOfDay);
        Double weekIncome = bookingRepository.getThisWeekIncomeByHelper(helperId, startOfWeek, endOfWeek);
        Double monthIncome = bookingRepository.getThisMonthIncomeByHelper(helperId, startOfMonth, endOfMonth);

        return new IncomeSummaryDTO(
            todayIncome == null ? 0.0 : todayIncome,
            weekIncome == null ? 0.0 : weekIncome,
            monthIncome == null ? 0.0 : monthIncome
        );
    }


    
       
    public Booking setBookingCharge(Long bookingId, Double charge) {
        Booking booking = bookingRepository.findById(bookingId)
            .orElseThrow(() -> new RuntimeException("Booking not found"));
        booking.setCharges(charge);
        System.out.println("Charge :" + charge);
        return bookingRepository.save(booking);
    }
    
    public Booking rateServiceByName(String helperName, Long bookingId, Double rating) {
        if (rating == null || rating < 0 || rating > 5) {
            throw new IllegalArgumentException("Rating must be from 0 to 5");
        }

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking Not Found"));

        Helper helper = helperRepository.findByName(helperName)  
                .orElseThrow(() -> new RuntimeException("Helper Not Found"));

        if (booking.getHelper() == null || !booking.getHelper().getId().equals(helper.getId())) {
            booking.setHelper(helper);
        }

        booking.setAssignedHelper(helper.getName());
        booking.setRating(rating);
        bookingRepository.save(booking);

        List<Booking> ratedBookings = bookingRepository.findByHelper_IdAndRatingIsNotNull(helper.getId());

        double avgRating = ratedBookings.stream()
                .mapToDouble(Booking::getRating)
                .average()
                .orElse(0.0);

        avgRating = Math.round(avgRating * 10.0) / 10.0;
        helper.setRating(avgRating);
        helperRepository.save(helper);

        return booking;
    }
    
    
    public List<BookingAssignment> getPendingAssignmentsForHelper(Long helperId) {
        helperRepository.findById(helperId)
                .orElseThrow(() -> new RuntimeException("Helper not found"));

        return bookingassignrepository.findByHelperIdAndAssignmentStatus(helperId, AssignmentStatus.PENDING);
    }


    public List<Booking> getBookingsForHelperWorkType(Long workTypeId) {
        return bookingRepository.findByWorkTypeIdAndBookingStatus(workTypeId, BookingStatus.PENDING);
    }

    
    
    
    public List<Booking> getBookingsForHelper(Long helperId) {
    	
        helperRepository.findById(helperId)
            .orElseThrow(() -> new RuntimeException("Helper not found"));

        List<BookingAssignment> assignments =
            bookingassignrepository.findByHelperIdAndAssignmentStatus(helperId, AssignmentStatus.PENDING);

        return assignments.stream()
                .map(BookingAssignment::getBooking)
                .collect(Collectors.toList());
    }


    public List<Booking> getCompletedBookingsOfHelper(Long helperId) {
        return bookingRepository.findByHelperIdAndAssignmentStatus(helperId, AssignmentStatus.COMPLETED);
    }

    public List<Booking> getuserbookings(Long userId){
    	return bookingRepository.findByUserId(userId);
    }
    
    
    
   
    public List<HelperEtaResponse> getAvailableHelpersWithEta(Long assignmentId) {
        BookingAssignment assignment = bookingassignrepository.findById(assignmentId)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));

        double destLat = assignment.getBooking().getLatitude();
        double destLon = assignment.getBooking().getLongitude();

        List<Helper> helpers = availhelpers(assignmentId);

        return helpers.stream()
                .map(helper -> {
                    LocalDateTime eta = calculateEta(helper, destLat, destLon);
                    return new HelperEtaResponse(helper, eta);
                })
                .collect(Collectors.toList());
    }

    
    @Transactional
    public void checkIn(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setCheckinTime(LocalDateTime.now());
        booking.setAssignmentStatus(AssignmentStatus.IN_PROGRESS); 
        bookingRepository.save(booking);
    }

    @Transactional
    public void checkOut(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setCheckoutTime(LocalDateTime.now());
        booking.setExpectedEndTime(LocalDateTime.now()); 
        booking.setAssignmentStatus(AssignmentStatus.WORK_DONE);  
        bookingRepository.save(booking);
    }

    
    
    }
    