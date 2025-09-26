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
import com.example.demo.model.Manager;
import com.example.demo.service.ManagerService;

@RestController
@RequestMapping("/manager")
public class ManagerController {
	
@Autowired
public ManagerService managerservice;	

@PostMapping("/create/{workflowInstanceId}")
public Manager createManager(@RequestBody Manager manager, @PathVariable("workflowInstanceId") Long workflowInstanceId){
	return managerservice.createManager(manager, workflowInstanceId);
}

@GetMapping
public List<Manager> getallManager(){
	return managerservice.getallManager();
}

@GetMapping("/{id}")
public Optional<Manager> getManagerbyId(@PathVariable("id") Long id) {
	return managerservice.getManagerbyId(id);
}

@PutMapping("/update")
public Manager updateManager(@RequestBody Manager manager) {
	return managerservice.updatemanager(manager);
}

@DeleteMapping("/{id}")
public void deletebyId(@PathVariable("id") Long id) {
	managerservice.deleteid(id);
}
}
