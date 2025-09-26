package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Principal;
import com.example.demo.service.Principalservice;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/principal")
public class PrincipalController {

@Autowired
public Principalservice principalservice;

@PostMapping("/create/{workflowInstanceId}")
public Principal createPrincipal(@RequestBody Principal principal, @PathVariable("workflowInstanceId") Long workflowInstanceId){
	return principalservice.createPrincipal(principal, workflowInstanceId);
}

@GetMapping
public List<Principal> getAllPrincipal() {
	return principalservice.getAllPrincipal();
}

@PutMapping("/update")
public Principal updateprincipal(@RequestBody Principal principal) {
	return principalservice.updateprincipal(principal);
}

@GetMapping("/{id}")
public Optional<Principal> getPrincipalById(@PathVariable("id") Long id) {
    return principalservice.getPrincipalById(id);
}

@DeleteMapping("/{id}")
public void deleteprincipalbyid(@PathVariable("id") Long id) {
	principalservice.deleteprincipalbyid(id);
}
}