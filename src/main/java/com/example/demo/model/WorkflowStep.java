package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="workflow_steps")
public class WorkflowStep {

	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    private String name;
	    private int stepOrder;

	    
	    @ManyToOne
	    @JoinColumn(name = "workflow_design_id")
	    @JsonBackReference
	    private WorkflowDesign workflowDesign;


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


		public int getStepOrder() {
			return stepOrder;
		}


		public void setStepOrder(int stepOrder) {
			this.stepOrder = stepOrder;
		}


		public WorkflowDesign getWorkflowDesign() {
			return workflowDesign;
		}


		public void setWorkflowDesign(WorkflowDesign workflowDesign) {
			this.workflowDesign = workflowDesign;
		} 
}