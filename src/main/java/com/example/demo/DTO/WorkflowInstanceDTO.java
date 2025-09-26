package com.example.demo.DTO;

import java.util.List;
import java.util.Date;

public class WorkflowInstanceDTO {
	
    private Long id;
    private String name;
    private String status;
    private Date createdAt;
    
    private List<WorkflowInstanceStepDTO> steps;
    
    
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
	public List<WorkflowInstanceStepDTO> getSteps() {
		return steps;
	}
	public void setSteps(List<WorkflowInstanceStepDTO> steps) {
		this.steps = steps;
	}


}