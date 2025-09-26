package com.example.demo.DTO;


public class BookingRequest {

    private String location;
    private Double latitude;
    private Double longitude;

    private String workType; 

    private String workDescription;

    private String timingOption; 

    private String preferredTime; 


	public String getLocation() {
		return location;
	}
	public Double getLatitude() {
		return latitude;
	}
	public Double getLongitude() {
		return longitude;
	}
	public String getWorkType() {
		return workType;
	}
	public String getWorkDescription() {
		return workDescription;
	}
	public String getTimingOption() {
		return timingOption;
	}
	public String getPreferredTime() {
		return preferredTime;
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
	public void setWorkType(String workType) {
		this.workType = workType;
	}
	public void setWorkDescription(String workDescription) {
		this.workDescription = workDescription;
	}
	public void setTimingOption(String timingOption) {
		this.timingOption = timingOption;
	}
	public void setPreferredTime(String preferredTime) {
		this.preferredTime = preferredTime;
	}

       
}
