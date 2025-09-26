package com.example.demo.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.WorkType;

public interface WorkTypeRepository extends JpaRepository<WorkType, Long> {
    WorkType findByName(String name);
    
    Optional<WorkType> findByNameIgnoreCase(String name);
}
