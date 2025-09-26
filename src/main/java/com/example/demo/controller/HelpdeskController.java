package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Helpdesk;
import com.example.demo.service.HelpdeskService;

@RestController
@RequestMapping("/helpdesk")
public class HelpdeskController {

@Autowired
public HelpdeskService helpdeskservice;

@PostMapping("/create/{workflowInstanceId}")
public Helpdesk createhelpdesk(@RequestBody Helpdesk helpdesk, @PathVariable("workflowInstanceId") Long workflowInstanceId){
	return helpdeskservice.createHelpdesk(helpdesk, workflowInstanceId);
	}
@GetMapping
public List<Helpdesk> getAllhelpdesk() {
	return helpdeskservice.getAllhelpdesk();
}

@PutMapping("/update")
public Helpdesk updatehelpdesk(@RequestBody Helpdesk helpdesk) {
	return helpdeskservice.updatehelpdesk(helpdesk);
}

@GetMapping("/{id}")
public Optional<Helpdesk> gethelpdeskById(@PathVariable("id") Long id) {
    return helpdeskservice.gethelpdeskById(id);
}

@DeleteMapping("/{id}")
public void deletehelpdeskbyid(@PathVariable("id") Long id) {
	helpdeskservice.deleteid(id);
}
}