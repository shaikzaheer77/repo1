package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.LocationSpot;

public interface LocationSpotRepository extends JpaRepository<LocationSpot, Long> {
    List<LocationSpot> findByPrimeLocationId(Long primeLocationId);
}