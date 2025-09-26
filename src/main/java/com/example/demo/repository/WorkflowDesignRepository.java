package com.example.demo.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.WorkflowDesign;

@Repository
public interface WorkflowDesignRepository extends JpaRepository<WorkflowDesign, Long> {
    // You can define custom query methods here if needed
}