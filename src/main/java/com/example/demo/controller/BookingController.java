package com.example.demo.controller;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.AcceptBookingRequest;
import com.example.demo.DTO.BookingRequest;
import com.example.demo.DTO.BookingStatusResponse;
import com.example.demo.DTO.HelperEtaResponse;
import com.example.demo.DTO.IncomeSummaryDTO;
import com.example.demo.model.Booking;
import com.example.demo.model.BookingAssignment;
import com.example.demo.model.Helper;
import com.example.demo.repository.BookingAssignmentRepository;
import com.example.demo.service.BookingService;

@RestController
@RequestMapping("/bookings")
@CrossOrigin(origins = "http://localhost:3000")
public class BookingController {

    @Autowired
    private BookingService bookingService;
    
    
    @Autowired
    private BookingAssignmentRepository bookingAssignment;


    @PostMapping
    public Booking createBooking(@RequestBody BookingRequest request) {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String userEmail;

        if (principal instanceof UserDetails) {
            userEmail = ((UserDetails) principal).getUsername();
        } else {
            userEmail = principal.toString();
        }

        return bookingService.saveBooking(request, userEmail);
    }


    @PostMapping("/{bookingId}/accept")
    public ResponseEntity<Map<String, String>> acceptBooking(
            @PathVariable("bookingId") Long bookingId,
            @RequestBody AcceptBookingRequest request) {  

        bookingService.acceptBookingByBookingId(
                bookingId,
                request.getHelperId(),
                request.getCharges(),
                request.getExpectedtimetofinish()
        );

        Map<String, String> response = new HashMap<>();
        response.put("message", "Booking accepted successfully with charges.");
        return ResponseEntity.ok(response);
    }

    

 

    @GetMapping("/income/{helperId}")
    public ResponseEntity<IncomeSummaryDTO> getIncomeSummary(@PathVariable("helperId") Long helperId) {
        return ResponseEntity.ok(bookingService.getHelperIncomeSummary(helperId));
    }

         @PostMapping("/{bookingId}/complete")
        public ResponseEntity<Map<String, String>> completeBooking(@PathVariable("bookingId") Long bookingId) {
    	bookingService.completeBooking(bookingId);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Booking completed!");
        
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}/cancel")
    public String cancelbooking(@PathVariable("id") Long bookingId) {
    	bookingService.cancelBooking(bookingId);
    	return "Booking Cancelled Successfully";
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Booking> getBookingById(@PathVariable("id") Long bookingId) {
        Booking booking = bookingService.getBookingById(bookingId);
        if (booking != null) {
            return ResponseEntity.ok(booking);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/{id}/status")
    public String getBookingStatus(@PathVariable("id") Long bookingId) {
        return bookingService.getBookingStatus(bookingId);
    }

 
    @GetMapping("/availhelpers/{assignmentId}")
    public List<Helper> availhelpers(@PathVariable("assignmentId") Long assignmentId) {
        return bookingService.availhelpers(assignmentId);
    }


    @PostMapping("/{bookingId}/reject/{helperId}")
    public ResponseEntity<Map<String, String>> rejectBooking(
            @PathVariable("bookingId") Long bookingId,
            @PathVariable("helperId") Long helperId) {

        bookingService.rejectBooking(bookingId, helperId);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Booking rejected successfully!");
        return ResponseEntity.ok(response);
    }


    
    
    @GetMapping("/{id}/statuswithhelper")
    public ResponseEntity<BookingStatusResponse> getBookingStatusWithHelper(@PathVariable("id") Long bookingId) {
        BookingStatusResponse response = bookingService.getBookingStatusWithHelper(bookingId);
        if (response != null) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/getallbookings")
    public List<Booking> getMyBookings() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String userEmail;

        if (principal instanceof UserDetails) {
            userEmail = ((UserDetails) principal).getUsername();
        } else {
            userEmail = principal.toString();
        }

        return bookingService.getBookingsByUser(userEmail);
    }
    
    @PostMapping("/{bookingId}/rate/{helperName}")
    public ResponseEntity<String> rateHelper(
            @PathVariable("bookingId") Long bookingId,
            @PathVariable("helperName") String helperName,
            @RequestBody Map<String, Double> requestBody) {

        Double rating = requestBody.get("rating");
        bookingService.rateServiceByName(helperName, bookingId, rating);

        return ResponseEntity.ok("Rating submitted successfully!");
    }
    
    @GetMapping("/assignments/pending/{helperId}")
    public ResponseEntity<List<BookingAssignment>> getPendingForHelper(@PathVariable("helperId") Long helperId) {
        return ResponseEntity.ok(bookingService.getPendingAssignmentsForHelper(helperId));
    }

    
    // Optional: Get only completed bookings
    @GetMapping("/helpers/completed/{helperId}")
    public List<Booking> getCompletedBookings(@PathVariable("helperId") Long helperId) {
        return bookingService.getCompletedBookingsOfHelper(helperId);
    }
    
    
    @GetMapping("/worktype/{workTypeId}")
    public List<Booking> getBookingsForWorkType(@PathVariable("workTypeId") Long workTypeId) {
        return bookingService.getBookingsForHelperWorkType(workTypeId);
    }
    
    
    @GetMapping("/helper/{helperId}")
    public ResponseEntity<List<Booking>> getBookingsForHelper(@PathVariable("helperId") Long helperId) {
        return ResponseEntity.ok(bookingService.getBookingsForHelper(helperId));
    }
    
    
    @GetMapping("/user/{userId}")
    public List<Booking> getuserofbooking(@PathVariable("userId") Long userId){
    	return bookingService.getuserbookings(userId);
    }
    
    
    @GetMapping("/availhelpers/{assignmentId}/eta")
    public List<HelperEtaResponse> getAvailableHelpersWithEta(@PathVariable("assignmentId") Long assignmentId) {
        return bookingService.getAvailableHelpersWithEta(assignmentId);
    }
    
    
 // ✅ Helper starts the job
    @PostMapping("/{bookingId}/checkin")
    public ResponseEntity<Map<String, String>> checkIn(@PathVariable("bookingId") Long bookingId) {
        bookingService.checkIn(bookingId);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Helper checked in successfully!");
        return ResponseEntity.ok(response);
    }

    // ✅ Helper ends the job
    @PostMapping("/{bookingId}/checkout")
    public ResponseEntity<Map<String, String>> checkOut(@PathVariable("bookingId") Long bookingId) {
        bookingService.checkOut(bookingId);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Helper checked out successfully!");
        return ResponseEntity.ok(response);
    }

}



//@PostMapping("/{bookingId}/accept")
//public ResponseEntity<Map<String, String>> acceptBooking(
//      @PathVariable("bookingId") Long bookingId,
//      @RequestBody Map<String, Object> requestBody,
//      @RequestBody Map<String, Object> expectedtimetofinish) {  
//
//  Long helperId = Long.valueOf(requestBody.get("helperId").toString());
//  Double charges = Double.valueOf(requestBody.get("charges").toString());
//
//  bookingService.acceptBookingByBookingId(bookingId, helperId, charges,expectedtimetofinish);
//
//  Map<String, String> response = new HashMap<>();
//  response.put("message", "Booking accepted successfully with charges.");
//  return ResponseEntity.ok(response);
//}

//@PostMapping("/{bookingId}/reject")
//public String rejectBooking(@PathVariable("bookingId") Long bookingId) {
//bookingService.rejectbooking(bookingId);
//return "Booking rejected!";
//}
//


//@GetMapping("/helper/{helperId}")
//public ResponseEntity<List<Booking>> getBookingsForHelper(@PathVariable("helperId") Long helperId) {
//return ResponseEntity.ok(bookingService.getBookingsForHelper(helperId));
//}


             ////////////////////////////////////// 6.27
//     @PostMapping("/{bookingId}/accept")
//     public ResponseEntity<Map<String, String>> acceptBooking(
//     @PathVariable("bookingId") Long bookingId,
//      @RequestBody Map<String, Long> requestBody) {  // Accept helperId from frontend
//
//     Long helperId = requestBody.get("helperId");
//     bookingService.acceptBookingByBookingId(bookingId, helperId);
//
//    Map<String, String> response = new HashMap<>();
//    response.put("message", "Booking accepted successfully.");
//    return ResponseEntity.ok(response);
//    }


//@GetMapping("/forHelper/{helperId}")
//public ResponseEntity<List<BookingAssignmentDTO>> getBookingsForHelper(@PathVariable("helperId") Long helperId) {
//List<BookingAssignment> assignments = bookingAssignment.findByHelperId(helperId);
//
//List<BookingAssignmentDTO> result = assignments.stream().map(assignment -> {
//    Booking b = assignment.getBooking();
//    return new BookingAssignmentDTO(
//        assignment.getId(),            
//        b.getLocation(),
//        b.getWorkDescription(),
//        b.getWorkType().getName(),
//        assignment.getStatus().name()
//    );
//}).collect(Collectors.toList());
//
//return ResponseEntity.ok(result);
//}

//@GetMapping("/getallbookings")
//public List<Booking> getallbookins(){
//return  bookingService.getallbooking(); 	
//}


//@PostMapping("/{assignmentId}/assign/{helperId}")
//public ResponseEntity<Map<String, String>> assignHelper(
//    @PathVariable("assignmentId") Long assignmentId,
//    @PathVariable("helperId") Long helperId,
//    @RequestParam("charges") Double charges) {
//bookingService.assignHelper(assignmentId, helperId,charges);
//
//Map<String, String> response = new HashMap<>();
//response.put("message", "Helper assigned successfully!");
//return ResponseEntity.ok(response);
//}


//@PostMapping("/{id}/accept")
//public ResponseEntity<Map<String, String>> acceptBooking(@PathVariable("id") Long assignmentId) {
//	bookingService.acceptBooking(assignmentId);
//
//Map<String, String> response = new HashMap<>();
//response.put("message", "Booking accepted!");
//
//return ResponseEntity.ok(response);
//}
//
//
//NEW ONe
//@PostMapping("/{assignmentId}/assign/{helperId}")
//public ResponseEntity<Map<String, String>> assignHelper(
//@PathVariable("assignmentId") Long assignmentId,
//@PathVariable("helperId") Long helperId,
//@RequestBody Map<String, Double> requestBody) {  
//
//Double charges = requestBody.get("charges");
//bookingService.assignHelper(assignmentId, helperId, charges);
//
//Map<String, String> response = new HashMap<>();
//response.put("message", "Helper assigned successfully!");
//return ResponseEntity.ok(response);
//}
//@PostMapping("/{id}/accept")
//public ResponseEntity<Map<String, String>> acceptBooking(@PathVariable("id") Long assignmentId) {
//bookingService.acceptBooking(assignmentId);
//
//Map<String, String> response = new HashMap<>();
//response.put("message", "Booking accepted. Please select helper.");
//return ResponseEntity.ok(response);
//}
//@GetMapping("/helpers/{helperId}/income")
//public Double getHelperIncome(@PathVariable("helperId") Long helperId) {
//return bookingService.getTotalIncome(helperId);
//}

