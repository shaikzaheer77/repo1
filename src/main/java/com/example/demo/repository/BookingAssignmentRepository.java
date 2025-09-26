package com.example.demo.repository;



import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.AssignmentStatus;
import com.example.demo.model.Booking;
import com.example.demo.model.BookingAssignment;
import com.example.demo.model.Helper;
import com.example.demo.model.WorkType;


public interface BookingAssignmentRepository extends JpaRepository<BookingAssignment, Long> {
	
	
    List<BookingAssignment> findByBookingId(Long bookingId);
    
    List<BookingAssignment> findByBookingAndAssignmentStatus(Booking booking, AssignmentStatus status);

	Collection<Helper> findByBooking(Booking booking);
	
	List<BookingAssignment> findByAssignmentStatus(AssignmentStatus status);
	
	List<BookingAssignment> findByHelperIdAndAssignmentStatus(Long helperId, AssignmentStatus status);

    boolean existsByBookingIdAndAssignmentStatus(Long bookingId, AssignmentStatus assignmentStatus);

	List<BookingAssignment> findByHelperId(Long helperId);

    List<BookingAssignment> findByBookingIdAndAssignmentStatus(Long bookingId, AssignmentStatus status);

	List<BookingAssignment> findByBooking_WorkTypeAndAssignmentStatus(WorkType workType, AssignmentStatus pending);
    
	Optional<BookingAssignment> findByBookingIdAndHelperId(Long bookingId, Long helperId);
	
	boolean existsByBookingAndHelperAndAssignmentStatus(Booking booking, Helper helper, AssignmentStatus assignmentStatus);

	boolean existsByBookingIdAndHelperId(Long id, Long id2);

	Optional<BookingAssignment> findByHelperAndAssignmentStatus(Helper helper, AssignmentStatus status);

//    List<BookingAssignment> findByHelperIdAndStatus(Long helperId, AssignmentStatus status);
}
