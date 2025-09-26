package com.example.demo.service;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.DTO.*;
import com.example.demo.model.*;
import com.example.demo.repository.*;

import jakarta.transaction.Transactional;

@Service
public class WorkflowService {
	
    @Autowired
    private WorkflowInstanceRepository workflowInstanceRepository;

    @Autowired
    private WorkflowStepRepository workflowStepRepository;
    
    @Autowired
    private WorkflowInstanceStepRepository workflowInstanceStepRepository;
    
    
    
    public WorkflowInstance getWorkflowInstance(Long id) {
    	
        WorkflowInstance instance = workflowInstanceRepository.findById(id).orElseThrow(() -> new RuntimeException("Instance not found"));
        WorkflowInstanceDTO dto = new WorkflowInstanceDTO();
        dto.setId(instance.getId());
        dto.setName(instance.getName());
        dto.setStatus(instance.getStatus());
        dto.setCreatedAt(instance.getCreatedAt());
        
        
        return instance;
    }
    
    
    
    @Transactional
    public WorkflowInstance startWorkflow(Long workflowDesignId) {
    	
    	System.out.println("IN THE WorkflowInstance deign id:"+workflowDesignId);
    	
        WorkflowDesign workflowDesign = new WorkflowDesign();
        workflowDesign.setId(workflowDesignId); // Fetch design from repository or by id

        
        WorkflowInstance workflowInstance = new WorkflowInstance();
        
        workflowInstance.setWorkflowDesign(workflowDesign);
        workflowInstance.setName("Workflow Instance " + new Date());
        workflowInstance.setStatus("In Progress");
        workflowInstance.setCreatedAt(new Date());

        
        // Initialize first step in WorkflowInstance
        WorkflowStep firstStep = workflowStepRepository.findFirstByWorkflowDesignIdOrderByStepOrderAsc(workflowDesignId);
        
        System.out.println(" THE WORKFLOWSTEO FIRSTSTEP :"+firstStep);
        
        workflowInstance.setCurrentStep(firstStep);
        
        
        workflowInstanceRepository.save(workflowInstance);
        
        //Initialize first step in WorkflowInstanceStep
        
        WorkflowInstanceStep instanceStep = new WorkflowInstanceStep();
        
        
        instanceStep.setWorkflowInstance(workflowInstance);
        instanceStep.setWorkflowStep(firstStep);
        workflowInstanceStepRepository.save(instanceStep);
        
        
        
        return workflowInstance;
        
    }
    
 
    public Long getMaxId() {
    	
    	return workflowInstanceRepository.findMAXId();
		
    }
    
    
    @Transactional
    public void completeCurrentStep(WorkflowInstance workflowInstance) {
    	
    	
        WorkflowStep currentStep = workflowInstance.getCurrentStep();
        
        System.out.println("THE BUTTON CLICK STEPS :"+currentStep);
        
        // Mark the current step as completed in WorkflowInstanceStep
        WorkflowInstanceStep instanceStep = workflowInstanceStepRepository.findByWorkflowInstanceAndWorkflowStep(workflowInstance, currentStep);
        instanceStep.setCompleted(true);
        instanceStep.setCompletedAt(new Date());
        instanceStep.setCompletedBy("sys");
        workflowInstanceStepRepository.save(instanceStep);


        // Find next step if exists
        
        
        WorkflowStep nextStep = workflowStepRepository.findNextStep(workflowInstance.getWorkflowDesign().getId(), currentStep.getStepOrder());
        
        
        
        if (nextStep != null) {
        	
        	System.out.println(" IN CONDITION nextStep :"+nextStep);
        	
        	workflowInstance.setCurrentStep(nextStep);
        	
        	
        	
            //Initialize next step in WorkflowInstanceStep
            WorkflowInstanceStep nextInstanceStep = new WorkflowInstanceStep();
            nextInstanceStep.setWorkflowInstance(workflowInstance);
            nextInstanceStep.setWorkflowStep(nextStep);
            workflowInstanceStepRepository.save(nextInstanceStep);
            

        } else {
        	
            // No next step, workflow instance is completed
            workflowInstance.setStatus("Completed");
            
        }

        
        workflowInstanceRepository.save(workflowInstance);

        

    }
    
   
    			
    
    @Transactional
    public WorkflowInstance getWorkflowInstanceById(Long workflowInstanceId) {

        System.out.println(" THE WorkflowInstance workflowInstanceId :"+workflowInstanceId);
        
        
        return workflowInstanceRepository.findById(workflowInstanceId)
                .orElseThrow(() -> new RuntimeException("Workflow instance not found"));
        
    }
    
    
    
    
    
    
    
    
    
    @Transactional
    public List<WorkflowInstanceStep> getWorkflowInstanceSteps(Long workflowInstanceId) {
    	
        // Fetch workflow design for the given instance to get total steps
        WorkflowInstance workflowInstance = workflowInstanceRepository.findById(workflowInstanceId)
                .orElseThrow(() -> new RuntimeException("Workflow instance not found"));

        // Fetch instance steps for the progress
        List<WorkflowInstanceStep> instanceSteps = workflowInstanceStepRepository.findByWorkflowInstance(workflowInstance);

        return instanceSteps;
     }
    
    
    
    
    
    @Transactional
    public WorkflowDesign getWorkflowDesign(Long workflowInstanceId) {
    	
        // Fetch workflow design for the given instance to get total steps
    	
        WorkflowInstance workflowInstance = workflowInstanceRepository.findById(workflowInstanceId)
                .orElseThrow(() -> new RuntimeException("Workflow instance not found"));

       
        System.out.println(" workflowInstance.getWorkflowDesign :"+workflowInstance.getWorkflowDesign().toString());
        
        return workflowInstance.getWorkflowDesign();

        
    }
  
}