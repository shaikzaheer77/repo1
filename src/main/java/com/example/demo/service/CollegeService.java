package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.College;
import com.example.demo.repository.CollegeRepository;

@Service
public class CollegeService {
	
@Autowired
private CollegeRepository collegerepository;

public College createstudent(College college) {
	return collegerepository.save(college);
}

}
