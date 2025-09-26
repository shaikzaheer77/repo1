package com.example.demo.service;

import com.example.demo.model.Driver;
import com.example.demo.repository.DriverRepository;
import com.example.demo.repository.LocationSpotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DriverService {

    @Autowired
    private DriverRepository driverRepo;

    @Autowired
    private LocationSpotRepository spotRepo;

    public Driver checkIn(Long driverId, Long spotId, double lat, double lng) {
        Driver driver = driverRepo.findById(driverId).orElseThrow();

        driver.setStatus(Driver.DriverStatus.CHECKED_IN);
        driver.setLatitude(lat);
        driver.setLongitude(lng);
        driver.setLocationSpot(spotRepo.findById(spotId).orElseThrow());
        driver.setPrimeLocation(driver.getLocationSpot().getPrimeLocation());
        return driverRepo.save(driver);
    }

    public Driver checkOut(Long driverId) {
        Driver driver = driverRepo.findById(driverId).orElseThrow();
        driver.setStatus(Driver.DriverStatus.CHECKED_OUT);
        return driverRepo.save(driver);
    }

    public Driver updateLocation(Long driverId, double lat, double lng) {
        Driver driver = driverRepo.findById(driverId).orElseThrow();
        driver.setLatitude(lat);
        driver.setLongitude(lng);
        return driverRepo.save(driver);
    }

    public List<Driver> getNearbyDrivers(double userLat, double userLng, double radiusKm) {
        return driverRepo.findByStatus(Driver.DriverStatus.CHECKED_IN)
                .stream()
                .filter(driver -> haversine(userLat, userLng, driver.getLatitude(), driver.getLongitude()) <= radiusKm)
                .collect(Collectors.toList());
    }

    private double haversine(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                 + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                 * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        return R * 2 * Math.asin(Math.sqrt(a));
    }
}
