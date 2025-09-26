package com.example.demo.controller;

import com.example.demo.model.Driver;
import com.example.demo.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/drivers")
public class DriverController {

    @Autowired
    private DriverService driverService;

    @PostMapping("/{id}/checkin")
    public Driver checkIn(@PathVariable("id") Long id,
                          @RequestParam("spotId") Long spotId,
                          @RequestParam("lat") double lat,
                          @RequestParam("lng") double lng) {
        return driverService.checkIn(id, spotId, lat, lng);
    }

    @PostMapping("/{id}/checkout")
    public Driver checkOut(@PathVariable("id") Long id) {
        return driverService.checkOut(id);
    }

    @PostMapping("/{id}/location")
    public Driver updateLocation(@PathVariable("id") Long id,
                                 @RequestParam("lat") double lat,
                                 @RequestParam("lng") double lng) {
        return driverService.updateLocation(id, lat, lng);
    }

    @GetMapping("/nearby")
    public List<Driver> getNearbyDrivers(@RequestParam double lat,
                                         @RequestParam double lng,
                                         @RequestParam double radiusKm) {
        return driverService.getNearbyDrivers(lat, lng, radiusKm);
    }
}
