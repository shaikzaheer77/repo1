package com.example.demo.controller;

import com.example.demo.model.LocationSpot;
import com.example.demo.service.LocationSpotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/spots")
public class LocationSpotController {

    @Autowired
    private LocationSpotService spotService;

    // Add a new spot (POST /spots/add)
    @PostMapping("/add")
    public LocationSpot addSpot(@RequestBody LocationSpot spot) {
        return spotService.addSpot(spot);
    }

    // Get all spots under a prime location (GET /spots/prime/{primeLocationId})
    @GetMapping("/prime/{primeLocationId}")
    public List<LocationSpot> getSpotsByPrimeLocation(@PathVariable Long primeLocationId) {
        return spotService.getSpotsByPrimeLocation(primeLocationId);
    }
}
