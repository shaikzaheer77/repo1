package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Admission;
import com.example.demo.model.Dataentry;
import com.example.demo.model.Managerview;
import com.example.demo.model.WorkflowInstance;
import com.example.demo.repository.AdmissionRepository;
import com.example.demo.repository.ManagerviewRepository;
import com.example.demo.repository.WorkflowInstanceRepository;

@Service
public class ManagerviewService {
	
    @Autowired
    private ManagerviewRepository managerviewrepository;
    
    @Autowired
    private WorkflowInstanceRepository workflowInstancerepository;
    
    @Autowired
   private WorkflowService workflowService;
    
    public  Managerview createManagerview( Managerview managerview, Long workflowInstanceId) {

    	 WorkflowInstance workflowInstance  = workflowInstancerepository.findById(workflowInstanceId)
	                .orElseThrow(() -> new RuntimeException("Workflow instance not found"));
    	
    	workflowService.completeCurrentStep(workflowInstance);
    	 Managerview savedmanagerview = managerviewrepository.save(managerview);
    	return savedmanagerview;
    }
	
	
    public List<Managerview> getAllManagerview() {
        return managerviewrepository.findAll();
    }
    
    
    public Optional<Managerview> getmanagerviewById(Long id) {
        return managerviewrepository.findById(id);
    }
    
	public Managerview updateManagerview(Managerview managerview) {
		return managerviewrepository.save(managerview);
	}

	public void deleteid(Long id) {
		managerviewrepository.deleteById(id);
	}

}
