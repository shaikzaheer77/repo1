package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.HelpDesk;
import com.example.demo.model.Principal;
import com.example.demo.model.WorkflowInstance;
import com.example.demo.repository.HelpDeskRepository;
import com.example.demo.repository.WorkflowInstanceRepository;

@Service
public class HelpDeskService {

    @Autowired
    private HelpDeskRepository helpdeskrepository;
    
    @Autowired
   private WorkflowService workflowService;
    
    @Autowired
    private WorkflowInstanceRepository workflowInstancerepository;
    
    public HelpDesk createhelpdesk(HelpDesk helpdesk, Long workflowInstanceId) {

   	 WorkflowInstance workflowInstance  = workflowInstancerepository.findById(workflowInstanceId)
	                .orElseThrow(() -> new RuntimeException("Workflow instance not found"));
   	
   	workflowService.completeCurrentStep(workflowInstance);
   	HelpDesk savedhelpdesk = helpdeskrepository.save(helpdesk);
   	return savedhelpdesk;
   }
    

    public List<HelpDesk> getAllhelpdesks() {
        return helpdeskrepository.findAll();
    }
    
    
    public Optional<HelpDesk> gethelpdeskById(Long id) {
        return helpdeskrepository.findById(id);
    }
    
	public HelpDesk updatehelpdesk(HelpDesk helpdesk) {
		return helpdeskrepository.save(helpdesk);
	}

	public void deletehelpdeskbyid( Long id) {
		helpdeskrepository.deleteById(id);
	}
}
