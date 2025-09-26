package com.example.demo.repository;

import com.example.demo.model.Mobiles;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MobilesRepository extends JpaRepository<Mobiles, Long> {
}