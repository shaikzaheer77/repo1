package com.example.demo.repository;

import java.time.LocalDateTime; 
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.model.AssignmentStatus;
import com.example.demo.model.Booking;
import com.example.demo.model.BookingStatus;
import com.example.demo.model.User;
import com.example.demo.model.WorkType;

public interface BookingRepository extends JpaRepository<Booking, Long> {

	List<Booking> findByHelper_IdAndRatingIsNotNull(Long helperId);

	List<Booking> findByUser(User user);
	
	List<Booking> findByHelperIdAndAssignmentStatus(Long helperId, AssignmentStatus assignmentStatus);
    
	List<Booking> findByWorkType(WorkType workType);
	
    List<Booking> findByWorkTypeAndAssignmentStatus(WorkType workType, AssignmentStatus assignmentStatus);

    List<Booking> findByWorkTypeIdAndBookingStatus(Long workTypeId, BookingStatus bookingStatus);
    
    List<Booking> findByUserId(Long userId);    
    

 // Today
    @Query("SELECT SUM(b.charges) FROM Booking b " +
           "WHERE b.helper.id = :helperId " +
           "AND b.assignmentStatus = com.example.demo.model.AssignmentStatus.COMPLETED " +
           "AND b.checkoutTime BETWEEN :startOfDay AND :endOfDay")
    Double getTodayIncomeByHelper(@Param("helperId") Long helperId,
                                  @Param("startOfDay") LocalDateTime startOfDay,
                                  @Param("endOfDay") LocalDateTime endOfDay);

    // This Week
    @Query("SELECT SUM(b.charges) FROM Booking b " +
           "WHERE b.helper.id = :helperId " +
           "AND b.assignmentStatus = com.example.demo.model.AssignmentStatus.COMPLETED " +
           "AND b.checkoutTime BETWEEN :startOfWeek AND :endOfWeek")
    Double getThisWeekIncomeByHelper(@Param("helperId") Long helperId,
                                     @Param("startOfWeek") LocalDateTime startOfWeek,
                                     @Param("endOfWeek") LocalDateTime endOfWeek);

    // This Month
    @Query("SELECT SUM(b.charges) FROM Booking b " +
           "WHERE b.helper.id = :helperId " +
           "AND b.assignmentStatus = com.example.demo.model.AssignmentStatus.COMPLETED " +
           "AND b.checkoutTime BETWEEN :startOfMonth AND :endOfMonth")
    Double getThisMonthIncomeByHelper(@Param("helperId") Long helperId,
                                      @Param("startOfMonth") LocalDateTime startOfMonth,
                                      @Param("endOfMonth") LocalDateTime endOfMonth);


    
    List<Booking> findByAssignmentStatus(AssignmentStatus assignmentStatus);

    
    Optional<Booking> findTopByHelperIdOrderByCheckinTimeDesc(Long helperId);
    
    
    Optional<Booking> findTopByHelperIdAndAssignmentStatusOrderByCheckoutTimeDesc(
    	    Long helperId, AssignmentStatus status);
    
    Optional<Booking> findTopByHelperIdOrderByCheckoutTimeDesc(Long helperId);
}


//@Query("SELECT SUM(b.charges) FROM Booking b WHERE b.helper.id = :helperId AND b.status = 'COMPLETED'")
//Double getTotalIncomeByHelper(@Param("helperId") Long helperId);

//
//// Today
//@Query("SELECT SUM(b.charges) FROM Booking b " +
//     "WHERE b.helper.id = :helperId AND b.bookingStatus = 'COMPLETED' " +
//     "AND b.bookingDate = :today")
//Double getTodayIncomeByHelper(@Param("helperId") Long helperId,
//                            @Param("today") LocalDate today);
//
//// This Week
//@Query("SELECT SUM(b.charges) FROM Booking b " +
//     "WHERE b.helper.id = :helperId AND b.bookingStatus = 'COMPLETED' " +
//     "AND b.bookingDate BETWEEN :startOfWeek AND :endOfWeek")
//Double getThisWeekIncomeByHelper(@Param("helperId") Long helperId,
//                               @Param("startOfWeek") LocalDate startOfWeek,
//                               @Param("endOfWeek") LocalDate endOfWeek);
//
//// This Month
//@Query("SELECT SUM(b.charges) FROM Booking b " +
//     "WHERE b.helper.id = :helperId AND b.bookingStatus = 'COMPLETED' " +
//     "AND b.bookingDate BETWEEN :startOfMonth AND :endOfMonth")
//Double getThisMonthIncomeByHelper(@Param("helperId") Long helperId,
//                                @Param("startOfMonth") LocalDate startOfMonth,
//                                @Param("endOfMonth") LocalDate endOfMonth);
//