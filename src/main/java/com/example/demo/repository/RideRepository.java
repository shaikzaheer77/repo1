package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Ride;

public interface RideRepository extends JpaRepository<Ride, Long> {

}
