package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Admission;
import com.example.demo.model.Bankform;
import com.example.demo.model.WorkflowInstance;
import com.example.demo.repository.BankformRepository;

@Service
public class BankformService {
	
@Autowired
public BankformRepository bankformrepository;

@Autowired
private WorkflowService workflowService;


public Bankform createbankform(Bankform bankform) {
    WorkflowInstance workflowInstanceId = workflowService.startWorkflow(2L);
	
	workflowService.completeCurrentStep(workflowInstanceId); 
	System.out.println("Received Aadhaar: " + bankform.getAadhaar());
	Bankform savedbankform = bankformrepository.save(bankform);
	return savedbankform;
}

public List<Bankform> getAllbankform() {
    return bankformrepository.findAll();
}


public Optional<Bankform> getbankformById(Long id) {
    return bankformrepository.findById(id);
}

public Bankform update(Bankform bankform) {
	return bankformrepository.save(bankform);
}

public void deleteid(Long id) {
	bankformrepository.deleteById(id);
}


}
