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

import com.example.demo.model.BankForm;
import com.example.demo.service.BankFormService;

@RestController
@RequestMapping("/bankform")
public class BankFormController {
	
@Autowired
public BankFormService bankformservice;	

@PostMapping("/create")
public BankForm createbankform(@RequestBody BankForm bankform) {
	return bankformservice.createbankform(bankform);
}

@GetMapping
public List<BankForm> getallforms(){
	return bankformservice.getallforms();
}

@GetMapping("/{id}")
public Optional<BankForm> getBankFormbyId(@PathVariable("id") Long id) {
	return bankformservice.getBankFormbyId(id);
}

@PutMapping("/update")
public BankForm updateform(@RequestBody BankForm bankform) {
	return bankformservice.updateform(bankform);
}

@DeleteMapping("/{id}")
public void deletebyId(@PathVariable("id") Long id) {
	bankformservice.deletebyId(id);
}
}
