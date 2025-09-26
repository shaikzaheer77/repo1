package com.example.demo.controller;

import com.example.demo.model.PrimeLocation;
import com.example.demo.service.PrimeLocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/primelocations")
public class PrimeLocationController {

    @Autowired
    private PrimeLocationService primeLocationService;

    // ✅ Create a new prime location (e.g., Kurnool)
    @PostMapping
    public PrimeLocation addPrimeLocation(@RequestBody PrimeLocation location) {
        return primeLocationService.addPrimeLocation(location);
    }

    // ✅ Get all prime locations
    @GetMapping
    public List<PrimeLocation> getAllPrimeLocations() {
        return primeLocationService.getAllPrimeLocations();
    }

    // ✅ Get one by ID
    @GetMapping("/{id}")
    public PrimeLocation getById(@PathVariable Long id) {
        return primeLocationService.getPrimeLocationById(id);
    }
}

