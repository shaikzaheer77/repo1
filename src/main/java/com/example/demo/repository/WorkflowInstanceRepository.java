package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.model.WorkflowInstance;

@Repository
public interface WorkflowInstanceRepository extends JpaRepository<WorkflowInstance, Long> {
	
	@Query("SELECT MAX(w.id) FROM WorkflowInstance w")
     Long findMAXId();
     
   
    // You can define custom query methods here if needed
}
