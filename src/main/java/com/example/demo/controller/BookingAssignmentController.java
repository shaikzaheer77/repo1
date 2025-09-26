package com.example.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.AssignmentStatus;
import com.example.demo.model.Booking;
import com.example.demo.model.BookingAssignment;
import com.example.demo.repository.BookingAssignmentRepository;
import com.example.demo.service.BookingAssignmentService;

@RestController
@RequestMapping("/assignments")
public class BookingAssignmentController {

    @Autowired
    private BookingAssignmentService bookingAssignmentService;
    
    @Autowired
    private BookingAssignmentRepository bookingAssignmentRepository;
    
    @PostMapping("/create")
    public Booking createBooking(@RequestBody Booking booking) {
        return bookingAssignmentService.createAndAssignBooking(booking);
    }

    @GetMapping("/pending")
    public List<BookingAssignment> getPendingAssignments() {
        return bookingAssignmentService.getPendingAssignments();
    }


    
    @PostMapping("/{id}/accept")
    public ResponseEntity<Map<String, String>> acceptBooking(@PathVariable("id") Long bookingId) {
        bookingAssignmentService.acceptBooking(bookingId);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Booking accepted!");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/complete")
    public String completeBooking(@PathVariable("id") Long id) {
        bookingAssignmentService.completeBooking(id);
        return "Booking completed!";
    }

//    @PostMapping("/{id}/reject")
//    public String rejectBooking(@PathVariable("id") Long id) {
//        bookingAssignmentService.rejectBooking(id);
//        return "Booking rejected!";
//    }
    
    @GetMapping("/byBooking/{bookingId}")
    public List<BookingAssignment> getAssignmentsByBooking(@PathVariable("bookingId") Long bookingId) {
        return bookingAssignmentService.getAssignmentsByBooking(bookingId);
    }
    
    
    @GetMapping("/assignments/pending/{helperId}")
    public List<BookingAssignment> getPendingAssignmentsForHelper(@PathVariable("helperId") Long helperId) {
        return bookingAssignmentRepository.findByHelperIdAndAssignmentStatus(helperId, AssignmentStatus.PENDING);
    }

}

