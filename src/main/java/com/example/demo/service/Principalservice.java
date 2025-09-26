package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.model.Principal;
import com.example.demo.model.WorkflowInstance;
import com.example.demo.repository.PrincipalRepository;
import com.example.demo.repository.WorkflowInstanceRepository;

@Service
public class Principalservice {
	
    @Autowired
    private PrincipalRepository principalrepository;
    
    @Autowired
   private WorkflowService workflowService;
    
    @Autowired
    private WorkflowInstanceRepository workflowInstancerepository;
    
    public Principal createPrincipal(Principal principal, Long workflowInstanceId) {

    	 WorkflowInstance workflowInstance  = workflowInstancerepository.findById(workflowInstanceId)
	                .orElseThrow(() -> new RuntimeException("Workflow instance not found"));
    	
    	workflowService.completeCurrentStep(workflowInstance);
    	Principal savedPrincipal = principalrepository.save(principal);
    	return savedPrincipal;
    }
	
    public List<Principal> getAllPrincipal() {
        return principalrepository.findAll();
    }
    
    
    public Optional<Principal> getPrincipalById(Long id) {
        return principalrepository.findById(id);
    }
    
	public Principal updateprincipal(Principal principal) {
		return principalrepository.save(principal);
	}

	public void deleteprincipalbyid( Long id) {
		principalrepository.deleteById(id);
	}

}
