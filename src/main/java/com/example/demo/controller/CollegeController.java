package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.College;
import com.example.demo.service.CollegeService;

@RestController
@RequestMapping("College")
public class CollegeController {
	
@Autowired
private CollegeService collgereservice;

@PostMapping("/post")
public College createstudent(@RequestBody College college) {
	return collgereservice.createstudent(college);
}



}
