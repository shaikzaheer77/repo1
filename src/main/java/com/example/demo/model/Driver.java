package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Driver {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Double latitude;
    private Double longitude;

    @ManyToOne
    @JsonBackReference
    private PrimeLocation primeLocation;

    @ManyToOne
    @JsonBackReference
    private LocationSpot locationSpot;
    

    @Enumerated(EnumType.STRING)
    private DriverStatus status;


    public enum DriverStatus {
        CHECKED_IN, CHECKED_OUT
    }

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public DriverStatus getStatus() {
		return status;
	}

	public Double getLatitude() {
		return latitude;
	}

	public Double getLongitude() {
		return longitude;
	}

	public PrimeLocation getPrimeLocation() {
		return primeLocation;
	}

	public LocationSpot getLocationSpot() {
		return locationSpot;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setStatus(DriverStatus status) {
		this.status = status;
	}

	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}

	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}

	public void setPrimeLocation(PrimeLocation primeLocation) {
		this.primeLocation = primeLocation;
	}

	public void setLocationSpot(LocationSpot locationSpot) {
		this.locationSpot = locationSpot;
	}


}
