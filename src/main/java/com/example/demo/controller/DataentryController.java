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
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Dataentry;
import com.example.demo.service.DataentryService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/dataentry")
public class DataentryController {

@Autowired
public DataentryService dataentryservice;


@PostMapping("/create/{workflowInstanceId}")
public Dataentry CreateDataEntry(@RequestBody Dataentry dataentry, @PathVariable("workflowInstanceId") Long workflowInstanceId) {
	return dataentryservice.createdataentry(dataentry, workflowInstanceId);
	}

@GetMapping
public  List<Dataentry> getallData() {
    return dataentryservice.getallData();
    }

@GetMapping("/{id}")
public Optional<Dataentry> getDatabyId(Long id) {
    return dataentryservice.getDatabyId(id);
}

@PutMapping
public Dataentry updateDataentry(Dataentry dataentry) {
	return dataentryservice.updateDataentry(dataentry);
}

@DeleteMapping("/{id}")
public void deleteid(Long id) {
	dataentryservice.deleteid(id);
}
}

