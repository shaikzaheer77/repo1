package com.example.demo.service;

import com.example.demo.model.PrimeLocation;
import com.example.demo.repository.PrimeLocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrimeLocationService {

    @Autowired
    private PrimeLocationRepository primeLocationRepo;

    public PrimeLocation addPrimeLocation(PrimeLocation location) {
        return primeLocationRepo.save(location);
    }

    public List<PrimeLocation> getAllPrimeLocations() {
        return primeLocationRepo.findAll();
    }

    public PrimeLocation getPrimeLocationById(Long id) {
        return primeLocationRepo.findById(id).orElseThrow(() -> new RuntimeException("Prime Location not found"));
    }
}
