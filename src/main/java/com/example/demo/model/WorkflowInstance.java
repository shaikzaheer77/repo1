package com.example.demo.model;

import java.util.Date;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="workflow_instance")
public class WorkflowInstance {
	
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String status;
    private Date createdAt;

    
    @ManyToOne
    @JoinColumn(name = "workflow_design_id")
    @JsonBackReference
    private WorkflowDesign workflowDesign;

    @ManyToOne
    @JoinColumn(name = "current_step_id")
    private WorkflowStep currentStep;
    
    
	public Long getId() {
		return id;
	}
	

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}

	public WorkflowDesign getWorkflowDesign() {
		return workflowDesign;
	}

	public void setWorkflowDesign(WorkflowDesign workflowDesign) {
		this.workflowDesign = workflowDesign;
	}


	public WorkflowStep getCurrentStep() {
		return currentStep;
	}

	public void setCurrentStep(WorkflowStep currentStep) {
		this.currentStep = currentStep;
	}

	
}
