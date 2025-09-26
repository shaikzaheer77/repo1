package com.example.demo.DTO;

import com.example.demo.model.AssignmentStatus;
import com.example.demo.model.Helper;

public class BookingStatusResponse {
	
	    private AssignmentStatus status;
	    private Helper helper;
	    private Long bookingId;
	    
	    
//	    public BookingStatusResponse(AssignmentStatus status, Helper helper) {
//	        this.status = status;
//	        this.helper = helper;
//	    }

	    public BookingStatusResponse(AssignmentStatus status, Helper helper, Long bookingId) {
	        this.status = status;
	        this.helper = helper;
	        this.bookingId = bookingId;
	    }

		public AssignmentStatus getStatus() {
			return status;
		}
		public Helper getHelper() {
			return helper;
		}
		public void setStatus(AssignmentStatus status) {
			this.status = status;
		}
		public void setHelper(Helper helper) {
			this.helper = helper;
		}

		public Long getBookingId() {
			return bookingId;
		}

		public void setBookingId(Long bookingId) {
			this.bookingId = bookingId;
		}

	    
	    
}
