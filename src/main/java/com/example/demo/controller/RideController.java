package com.example.demo.controller;

import com.example.demo.model.Ride;
import com.example.demo.service.RideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rides")
public class RideController {

    @Autowired
    private RideService rideService;

    @PostMapping("/request")
    public Ride requestRide(@RequestParam("driverId") Long driverId,
                            @RequestParam("userLat") double userLat,
                            @RequestParam("userLng") double userLng) {
        return rideService.requestRide(driverId, userLat, userLng);
    }

    @PostMapping("/{rideId}/status")
    public Ride updateStatus(@PathVariable("rideId") Long rideId, @RequestParam("status") Ride.RideStatus status) {
        return rideService.updateRideStatus(rideId, status);
    }
}
