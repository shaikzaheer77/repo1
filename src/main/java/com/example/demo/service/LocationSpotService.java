package com.example.demo.service;

import com.example.demo.model.LocationSpot;
import com.example.demo.repository.LocationSpotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LocationSpotService {

    @Autowired
    private LocationSpotRepository locationSpotRepository;

    // Add a new location spot
    public LocationSpot addSpot(LocationSpot spot) {
        return locationSpotRepository.save(spot);
    }

    // Get all spots under a PrimeLocation by its ID
    public List<LocationSpot> getSpotsByPrimeLocation(Long primeLocationId) {
        return locationSpotRepository.findByPrimeLocationId(primeLocationId);
    }
}
