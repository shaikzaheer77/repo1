package com.example.demo.DTO;

import com.example.demo.model.LocationSpot;
import com.example.demo.model.PrimeLocation;
import com.example.demo.model.Driver.DriverStatus;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;

public class DriverDto {

    private String name;

    @Enumerated(EnumType.STRING)
    private DriverStatus status;

    private Double latitude;
    private Double longitude;

    @ManyToOne
    private PrimeLocation primeLocation;

    @ManyToOne
    private LocationSpot locationSpot;

    public enum DriverStatus {
        CHECKED_IN, CHECKED_OUT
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
