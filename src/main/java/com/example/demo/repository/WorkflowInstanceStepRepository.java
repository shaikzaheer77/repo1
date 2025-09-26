package com.example.demo.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.WorkflowInstance;
import com.example.demo.model.WorkflowInstanceStep;
import com.example.demo.model.WorkflowStep;





@Repository
public interface WorkflowInstanceStepRepository extends JpaRepository<WorkflowInstanceStep, Long> {
	
   
	WorkflowInstanceStep findByWorkflowInstanceAndWorkflowStep(WorkflowInstance workflowInstance, WorkflowStep workflowStep);
	
	
    List<WorkflowInstanceStep> findByWorkflowInstance(WorkflowInstance workflowInstance);
    
    
    
    
}
