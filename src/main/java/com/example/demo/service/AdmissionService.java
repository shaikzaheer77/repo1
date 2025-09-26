package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.model.Admission;
import com.example.demo.model.AdmissionResponse;
import com.example.demo.model.WorkflowInstance;
import com.example.demo.repository.AdmissionRepository;

@Service
public class AdmissionService {
	
    @Autowired
    private AdmissionRepository admissionrepository;
    
    @Autowired
   private WorkflowService workflowService;
    
    public Admission createadmission(Admission admission) {
        WorkflowInstance workflowInstanceId = workflowService.startWorkflow(1l);
    	
    	workflowService.completeCurrentStep(workflowInstanceId); 
    	
    	System.out.println("SSSSSSS = " + admission);
    	Admission savedAdmission = admissionrepository.save(admission);
    	return savedAdmission;
    }
    

	
    public List<Admission> getAllAdmission() {
        return admissionrepository.findAll();
    }
    
    
    public Optional<Admission> getAdmissionById(Long id) {
        return admissionrepository.findById(id);
    }
    
	public Admission update(Admission admission) {
		return admissionrepository.save(admission);
	}

	public void deleteid(Long id) {
		admissionrepository.deleteById(id);
	}

}
