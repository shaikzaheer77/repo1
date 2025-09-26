package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.BankForm;
import com.example.demo.model.WorkflowInstance;
import com.example.demo.repository.BankFormRepository;

@Service
public class BankFormService {

@Autowired
public BankFormRepository bankformrepository;

@Autowired
private WorkflowService workflowService;

public BankForm createbankform(BankForm bankform) {
	  WorkflowInstance workflowInstanceId = workflowService.startWorkflow(1l);
		workflowService.completeCurrentStep(workflowInstanceId); 
		
		BankForm savedBankForm= bankformrepository.save(bankform);
    	return savedBankForm;
    }

public List<BankForm> getallforms(){
	return bankformrepository.findAll();
}

public Optional<BankForm> getBankFormbyId(Long id) {
	return bankformrepository.findById(id);
}

public BankForm updateform(BankForm bankform) {
	return bankformrepository.save(bankform);
}
public void deletebyId(Long id) {
	bankformrepository.deleteById(id);
}


}
