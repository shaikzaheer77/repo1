package com.example.demo.model;

import jakarta.persistence.*;

@Entity
public class Helper {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;  
    private Double latitude;
    private Double longitude;
    private String contact;
    private Double rating;
    private Double charges;
    
    
    @Column(unique = true)
    private String username;
    
    @Column(unique = true, nullable = false)
    private String email;  

    private String password;
  
    
//    private String role; // e.g. "JL", "ADMIN"
    
    @Enumerated(EnumType.STRING)
    private HelperStatus status; 

    @ManyToOne
    @JoinColumn(name = "work_type_id")
    private WorkType workType;
    
    

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}
	
	

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public Double getLatitude() {
		return latitude;
	}

	public Double getLongitude() {
		return longitude;
	}

	public HelperStatus getStatus() {
		return status;
	}

	public WorkType getWorkType() {
		return workType;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}

	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}

	public void setStatus(HelperStatus status) {
		this.status = status;
	}

	public void setWorkType(WorkType workType) {
		this.workType = workType;
	}

	public Double getRating() {
		return rating;
	}

	public void setRating(Double rating) {
		this.rating = rating;
	}

	public String getUsername() {
		return username;
	}

	public String getPassword() {
		return password;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Double getCharges() {
		return charges;
	}

	public void setCharges(Double charges) {
		this.charges = charges;
	}


}
