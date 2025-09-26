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
import com.example.demo.model.Admission;
import com.example.demo.model.Bankform;
import com.example.demo.service.AdmissionService;
import com.example.demo.service.BankformService;

@RestController
@RequestMapping("/Bankform")
public class BankformController {

    @Autowired
    private BankformService bankformservice;
    
 @PostMapping("/create")
 public Bankform createBankform(@RequestBody Bankform bankform) {
    return bankformservice.createbankform(bankform);
 }
 
 @GetMapping
 public List<Bankform> getAllbankform() {
     return bankformservice.getAllbankform();
 }
 
 @GetMapping("/{id}")
 public Optional<Bankform> getbankformById(@PathVariable("id") Long id) {
     return bankformservice.getbankformById(id);
 }
 
 @PutMapping("/{id}")
 public Bankform update(@PathVariable("id") Long id, @RequestBody Bankform bankform) {
		return bankformservice.update(bankform);
 }
 
 @DeleteMapping("/{id}")
 public void deletebankform(@PathVariable("id") Long id) {
	 bankformservice.deleteid(id);
 }
 
}
