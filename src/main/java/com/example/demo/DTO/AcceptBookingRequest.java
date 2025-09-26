package com.example.demo.DTO;

import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;

public class AcceptBookingRequest {
	
    private Long helperId;
    private Double charges;
    
    
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm:ss")
    private LocalTime expectedtimetofinish;
	public Long getHelperId() {
		return helperId;
	}
	public Double getCharges() {
		return charges;
	}
	public LocalTime getExpectedtimetofinish() {
		return expectedtimetofinish;
	}
	public void setHelperId(Long helperId) {
		this.helperId = helperId;
	}
	public void setCharges(Double charges) {
		this.charges = charges;
	}
	public void setExpectedtimetofinish(LocalTime expectedtimetofinish) {
		this.expectedtimetofinish = expectedtimetofinish;
	}
    
    
    
    

}
