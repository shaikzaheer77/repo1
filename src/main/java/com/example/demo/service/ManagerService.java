package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Dataentry;
import com.example.demo.model.Manager;
import com.example.demo.model.WorkflowInstance;
import com.example.demo.repository.DataentryRepository;
import com.example.demo.repository.ManagerRepository;
import com.example.demo.repository.WorkflowInstanceRepository;

@Service
public class ManagerService {

    @Autowired
    private ManagerRepository managerrepository;
    
    @Autowired
   private WorkflowService workflowService;
    
    @Autowired
    private WorkflowInstanceRepository workflowInstancerepository;
    
    public Manager createManager(Manager manager, Long workflowInstanceId) {
	
    	 WorkflowInstance workflowInstance  = workflowInstancerepository.findById(workflowInstanceId)
	                .orElseThrow(() -> new RuntimeException("Workflow instance not found"));
    	
    	workflowService.completeCurrentStep(workflowInstance);
    	Manager savedmanager = managerrepository.save(manager);
    	return savedmanager;
    }
	
    public List<Manager> getallManager() {
        return managerrepository.findAll();
    }
    
    
    public Optional<Manager> getManagerbyId(Long id) {
        return managerrepository.findById(id);
    }
    
	public Manager updatemanager(Manager manager) {
		return managerrepository.save(manager);
	}

	public void deleteid(Long id) {
		managerrepository.deleteById(id);
	}
}