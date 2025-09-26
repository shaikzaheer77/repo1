package com.example.demo.service;

import com.example.demo.model.Driver;
import com.example.demo.model.Ride;
import com.example.demo.repository.DriverRepository;
import com.example.demo.repository.RideRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class RideService {

    @Autowired
    private RideRepository rideRepository;

    @Autowired
    private DriverRepository driverRepository;

    public Ride requestRide(Long driverId, double userLat, double userLng) {
        Driver driver = driverRepository.findById(driverId).orElseThrow();
        if (driver.getStatus() != Driver.DriverStatus.CHECKED_IN) {
            throw new RuntimeException("Driver not available");
        }

        Ride ride = new Ride();
        ride.setDriver(driver);
        ride.setUserLatitude(userLat);
        ride.setUserLongitude(userLng);
        ride.setStatus(Ride.RideStatus.REQUESTED);
        ride.setRequestedAt(LocalDateTime.now());

        return rideRepository.save(ride);
    }

    public Ride updateRideStatus(Long rideId, Ride.RideStatus status) {
        Ride ride = rideRepository.findById(rideId).orElseThrow();
        ride.setStatus(status);
        switch (status) {
            case ACCEPTED -> ride.setAcceptedAt(LocalDateTime.now());
            case STARTED -> ride.setStartedAt(LocalDateTime.now());
            case COMPLETED, CANCELLED -> ride.setCompletedAt(LocalDateTime.now());
        }
        return rideRepository.save(ride);
    }
}
