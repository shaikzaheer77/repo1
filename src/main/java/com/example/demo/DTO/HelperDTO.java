package com.example.demo.DTO;

import com.example.demo.model.Helper;

public class HelperDTO {
    private Long id;
    private String name;
    private Double latitude;
    private Double longitude;
    private String status;
    private String work_type;
    private String contact; 

    public HelperDTO(Helper helper) {
        this.id = helper.getId();
        this.name = helper.getName();
        this.latitude = helper.getLatitude();
        this.longitude = helper.getLongitude();
        this.status = helper.getStatus().name(); // Enum to String
        this.contact =  helper.getContact();
        this.work_type = helper.getWorkType() != null ? helper.getWorkType().getName() : null;
    }

    // Getters and setters (or use Lombok @Getter/@Setter)
    public Long getId() { return id; }
    public String getName() { return name; }
    public Double getLatitude() { return latitude; }
    public Double getLongitude() { return longitude; }
    public String getStatus() { return status; }
    public String getWork_type() { return work_type; }
    

    public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    public void setStatus(String status) { this.status = status; }
    public void setWork_type(String work_type) { this.work_type = work_type; }
}
