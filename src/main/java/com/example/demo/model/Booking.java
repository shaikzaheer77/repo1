package com.example.demo.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String location;
    private Double latitude;
    private Double longitude;
    private String worktype;
    private Double rating;
    private LocalTime expectedtimetofinish;
    private LocalDateTime eta;   
    private String workDescription;
    private LocalDateTime preferredTime;
    private String assignedHelper;
    private String contact;
    private Double charges;
    
    @Column(name = "checkin_time")
    private LocalDateTime checkinTime;

    @Column(name = "checkout_time")
    private LocalDateTime checkoutTime;  

    @Column(name = "expected_end_time")
    private LocalDateTime expectedEndTime;
    
    @Column(name = "booking_date")
    private LocalDate bookingDate; 

    @Enumerated(EnumType.STRING)
    private BookingStatus bookingStatus = BookingStatus.PENDING;  
    
    @Enumerated(EnumType.STRING)
    private AssignmentStatus assignmentStatus = AssignmentStatus.PENDING;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "work_type_id")
    private WorkType workType;

    @ManyToOne
    @JoinColumn(name = "helper_id")
    private Helper helper;

    
	public Long getId() {
		return id;
	}
	public String getLocation() {
		return location;
	}
	public Double getLatitude() {
		return latitude;
	}
	public Double getLongitude() {
		return longitude;
	}
	public WorkType getWorkType() {
		return workType;
	}
	public String getWorkDescription() {
		return workDescription;
	}

	public LocalDateTime getPreferredTime() {
		return preferredTime;
	}
	
	public void setId(Long id) {
		this.id = id;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}
	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}
	public void setWorkType(WorkType workType) {
		this.workType = workType;
	}
	public void setWorkDescription(String workDescription) {
		this.workDescription = workDescription;
	}

	public void setPreferredTime(LocalDateTime preferredTime) {
		this.preferredTime = preferredTime;
	}

	public String getAssignedHelper() {
		return assignedHelper;
	}
	public void setAssignedHelper(String assignedHelper) {
		this.assignedHelper = assignedHelper;
	}
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	public Double getCharges() {
		return charges;
	}
	public void setCharges(Double charges) {
		this.charges = charges;
	}
	public String getWorktype() {
		return worktype;
	}
	public void setWorktype(String worktype) {
		this.worktype = worktype;
	}
	public Double getRating() {
		return rating;
	}
	public void setRating(Double rating) {
		this.rating = rating;
	}
	public Helper getHelper() {
		return helper;
	}
	public void setHelper(Helper helper) {
		this.helper = helper;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}

	public LocalDate getBookingDate() {
		return bookingDate;
	}
	public void setBookingDate(LocalDate bookingDate) {
		this.bookingDate = bookingDate;
	}
	public LocalDateTime getEta() {
		return eta;
	}
	public void setEta(LocalDateTime eta) {
		this.eta = eta;
	}
	public BookingStatus getBookingStatus() {
		return bookingStatus;
	}
	public void setBookingStatus(BookingStatus bookingStatus) {
		this.bookingStatus = bookingStatus;
	}

	public LocalDateTime getCheckoutTime() {
		return checkoutTime;
	}

	public void setCheckoutTime(LocalDateTime checkoutTime) {
		this.checkoutTime = checkoutTime;
	}
	public LocalDateTime getCheckinTime() {
		return checkinTime;
	}
	public LocalDateTime getExpectedEndTime() {
		return expectedEndTime;
	}
	public void setCheckinTime(LocalDateTime checkinTime) {
		this.checkinTime = checkinTime;
	}
	public void setExpectedEndTime(LocalDateTime expectedEndTime) {
		this.expectedEndTime = expectedEndTime;
	}
	public LocalTime getExpectedtimetofinish() {
		return expectedtimetofinish;
	}
	public AssignmentStatus getAssignmentStatus() {
		return assignmentStatus;
	}
	public void setExpectedtimetofinish(LocalTime expectedtimetofinish) {
		this.expectedtimetofinish = expectedtimetofinish;
	}
	public void setAssignmentStatus(AssignmentStatus assignmentStatus) {
		this.assignmentStatus = assignmentStatus;
	}
	
	
//  private LocalDateTime visitingTime;  
//  private String timingOption; 
//	public String getTimingOption() {
//	return timingOption;
//}
//	public void setTimingOption(String timingOption) {
//	this.timingOption = timingOption;
//}
//	public LocalDateTime getVisitingTime() {
//	return visitingTime;
//}
//	public void setVisitingTime(LocalDateTime visitingTime) {
//	this.visitingTime = visitingTime;
//}
	
	
}
