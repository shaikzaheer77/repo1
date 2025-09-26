package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.WorkflowInstanceDTO;
import com.example.demo.model.WorkflowDesign;
import com.example.demo.model.WorkflowInstance;
import com.example.demo.model.WorkflowInstanceStep;
import com.example.demo.service.WorkflowService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/workflows")
public class WorkflowController {
	
    @Autowired
    private WorkflowService workflowService;

    @GetMapping("/instance/{id}")
    public WorkflowInstance getWorkflowInstance(@PathVariable("id") Long id) {
    	
        WorkflowInstance workflowInstance = workflowService.getWorkflowInstance(id);
        
        return workflowInstance;
        
    }

    @PostMapping("/start/{workflowDesignId}")
    public ResponseEntity<WorkflowInstance> startWorkflow(@PathVariable("workflowDesignId") Long workflowDesignId) {
    	
    	System.out.println("FROM THE REACT JS DESIGN ID :"+workflowDesignId);
    	
        WorkflowInstance workflowInstance = workflowService.startWorkflow(workflowDesignId);
        
        return new ResponseEntity<>(workflowInstance, HttpStatus.CREATED);
 
    }

     @GetMapping("/latestId")
     public Long getMaxId() {
    	 
    	 return workflowService.getMaxId();
     }

    @PostMapping("/complete-step/{workflowInstanceId}")
    public ResponseEntity<Void> completeCurrentStep(@PathVariable("workflowInstanceId") Long workflowInstanceId) {
    	
    	System.out.println("FRON THE REACT JS DESIGN ID :"+workflowInstanceId+" the response");
    	
    	
        WorkflowInstance workflowInstance = workflowService.getWorkflowInstanceById(workflowInstanceId);
               

        workflowService.completeCurrentStep(workflowInstance);

        return ResponseEntity.ok().build();
        
    }

    @GetMapping("/instance/{workflowInstanceId}/steps")
    public List<WorkflowInstanceStep> getWorkflowInstanceSteps(@PathVariable("workflowInstanceId") Long workflowInstanceId) {
    	
    	
    	
    	List<WorkflowInstanceStep> instanceSteps = workflowService.getWorkflowInstanceSteps(workflowInstanceId);
        return instanceSteps;
    }

    @GetMapping("/design/{workflowInstanceId}")
    public WorkflowDesign getWorkflowDesignSteps(@PathVariable("workflowInstanceId") Long workflowInstanceId) {
    	
    	WorkflowDesign workflowDesign = workflowService.getWorkflowDesign(workflowInstanceId);
    	
        return workflowDesign;
    }
}