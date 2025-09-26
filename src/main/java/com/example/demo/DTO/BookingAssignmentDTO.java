package com.example.demo.DTO;

public class BookingAssignmentDTO {
    private Long assignmentId;
    private String location;
    private String workDescription;
    private String serviceType;
    private String status;
    
    
    public BookingAssignmentDTO(Long assignmentId, String location, String workDescription, String serviceType, String status) {
        this.assignmentId = assignmentId;
        this.location = location;
        this.workDescription = workDescription;
        this.serviceType = serviceType;
        this.status = status;
    }
    
	public Long getAssignmentId() {
		return assignmentId;
	}
	public String getLocation() {
		return location;
	}
	public String getWorkDescription() {
		return workDescription;
	}
	public String getServiceType() {
		return serviceType;
	}
	public String getStatus() {
		return status;
	}
	public void setAssignmentId(Long assignmentId) {
		this.assignmentId = assignmentId;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public void setWorkDescription(String workDescription) {
		this.workDescription = workDescription;
	}
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}
	public void setStatus(String status) {
		this.status = status;
	}

}
