package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Dataentry;
import com.example.demo.model.WorkflowInstance;
import com.example.demo.repository.DataentryRepository;
import com.example.demo.repository.WorkflowInstanceRepository;

@Service
public class DataentryService {
	
    @Autowired
    private DataentryRepository dataentryrepository;
    
    @Autowired
   private WorkflowService workflowService;
    
    @Autowired
    private WorkflowInstanceRepository workflowInstancerepository;
    
    public Dataentry createdataentry(Dataentry dataentry, Long workflowInstanceId) {
//        WorkflowInstance workflowInstanceId = workflowService.startWorkflow(1l);
    	
    	 WorkflowInstance workflowInstance  = workflowInstancerepository.findById(workflowInstanceId)
	                .orElseThrow(() -> new RuntimeException("Workflow instance not found"));
    	
    	workflowService.completeCurrentStep(workflowInstance);
    	Dataentry savedData = dataentryrepository.save(dataentry);
    	return savedData;
    }
	
    public List<Dataentry> getallData() {
        return dataentryrepository.findAll();
    }
    
    
    public Optional<Dataentry> getDatabyId(Long id) {
        return dataentryrepository.findById(id);
    }
    
	public Dataentry updateDataentry(Dataentry dataentry) {
		return dataentryrepository.save(dataentry);
	}

	public void deleteid(Long id) {
		dataentryrepository.deleteById(id);
	}

}
