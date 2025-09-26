package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.service.StaffmembersService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/staffmembers")
public class StaffmembersController {
	
@Autowired
private StaffmembersService staffmembersservice;
	
@PostMapping("/upload")
public String savestafffromexcel(@RequestParam("file") MultipartFile file) {
	staffmembersservice.savestafffromexcel(file);
	return "Excel Sheet saved successfully.";
}
}
