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

import com.example.demo.model.HelpDesk;
import com.example.demo.service.HelpDeskService;

@RestController
@RequestMapping("/helpDesk")
public class HelpDeskController {

	@Autowired
	public HelpDeskService helpdeskservice;

	@PostMapping("/create/{workflowInstanceId}")
	public HelpDesk createPrincipal(@RequestBody HelpDesk helpdesk, @PathVariable("workflowInstanceId") Long workflowInstanceId){
		return helpdeskservice.createhelpdesk(helpdesk, workflowInstanceId);
	}

	@GetMapping
	public List<HelpDesk> getAllPrincipal() {
		return helpdeskservice.getAllhelpdesks();
	}

	@PutMapping("/update")
	public HelpDesk updatehelpdesk(@RequestBody HelpDesk helpdesk) {
		return helpdeskservice.updatehelpdesk(helpdesk);
	}

	@GetMapping("/{id}")
	public Optional<HelpDesk> gethelpdeskById(@PathVariable("id") Long id) {
	    return helpdeskservice.gethelpdeskById(id);
	}

	@DeleteMapping("/{id}")
	public void deletehelpdeskbyid(@PathVariable("id") Long id) {
		helpdeskservice.deletehelpdeskbyid(id);
	}
	}
