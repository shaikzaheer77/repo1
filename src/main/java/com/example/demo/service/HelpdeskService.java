package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.model.Helpdesk;
import com.example.demo.model.Principal;
import com.example.demo.model.WorkflowInstance;
import com.example.demo.repository.HelpdeskRepository;
import com.example.demo.repository.WorkflowInstanceRepository;

@Service
public class HelpdeskService {
	
    @Autowired
    private HelpdeskRepository helpdeskrepository;
    
    @Autowired
   private WorkflowService workflowService;
    
    @Autowired
    private WorkflowInstanceRepository workflowInstancerepository;
    
    public Helpdesk createHelpdesk(Helpdesk helpdesk, Long workflowInstanceId) {

    	 WorkflowInstance workflowInstance  = workflowInstancerepository.findById(workflowInstanceId)
	                .orElseThrow(() -> new RuntimeException("Workflow instance not found"));
    	
    	workflowService.completeCurrentStep(workflowInstance);
    	Helpdesk savedHelpdesk = helpdeskrepository.save(helpdesk);
    	return savedHelpdesk;
    }
	
    public List<Helpdesk> getAllhelpdesk() {
        return helpdeskrepository.findAll();
    }
    
    
    public Optional<Helpdesk> gethelpdeskById(Long id) {
        return helpdeskrepository.findById(id);
    }
    
	public Helpdesk updatehelpdesk(Helpdesk helpdesk) {
		return helpdeskrepository.save(helpdesk);
	}

	public void deleteid(Long id) {
		helpdeskrepository.deleteById(id);
	}

}
