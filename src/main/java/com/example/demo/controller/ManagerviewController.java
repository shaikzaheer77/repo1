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

import com.example.demo.model.Dataentry;
import com.example.demo.model.Managerview;
import com.example.demo.service.DataentryService;
import com.example.demo.service.ManagerviewService;

@RestController
@RequestMapping("/managerview")
public class ManagerviewController {

@Autowired
public ManagerviewService managerviewservice;


@PostMapping("/create/{workflowInstanceId}")
public Managerview CreateManagerview(@RequestBody Managerview managerview, @PathVariable("workflowInstanceId") Long workflowInstanceId) {
	return managerviewservice.createManagerview(managerview, workflowInstanceId);
	}

@GetMapping
public  List<Managerview> getallManagerview() {
    return managerviewservice.getAllManagerview();
    }

@GetMapping("/{id}")
public Optional<Managerview> getManagerviewbyId(Long id) {
    return managerviewservice.getmanagerviewById(id);
}

@PutMapping
public Managerview updateManagerview(Managerview managerview) {
	return managerviewservice.updateManagerview(managerview);
}

@DeleteMapping("/{id}")
public void deleteid(Long id) {
	managerviewservice.deleteid(id);
}
}

