package com.example.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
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

import com.example.demo.model.Doctor;
import com.example.demo.service.DoctorService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/doctors")
public class DoctorController {
		
		@Autowired
		private DoctorService doctorservice;
		
		//ADD Doctor
		
		@PostMapping("/post")
		public Doctor createdoctor(@RequestBody Doctor doctor) {
			 return doctorservice.createdoctor(doctor);
		}
		
		//GET Doctor BY ID
		@GetMapping("/getbyId/{Id}")
		public Optional<Doctor> getdoctorbyId(@PathVariable("Id") Long Id) {
			return doctorservice.getdoctorbyId(Id);
		}
		
		//GET Doctor BY ID
		@GetMapping("/getalldoctor")
		public List<Doctor> Getalldoctor(){
			return doctorservice.getalldoctors();
		}
		
		//DELETE Doctor BY ID
		@DeleteMapping("/deletebyId/{id}")
		public void deletebyId(@PathVariable("id") Long Id) {
			doctorservice.deletedoctorbyId(Id);
		}
		
		//UPDATE Doctor
		
		@PutMapping("/updatedoctor/{id}")
		public Doctor updatedoctor(@RequestBody Doctor doctor,@PathVariable("id") Long Id) {
			return doctorservice.updatesdoctor(doctor, Id);
		}
		
		//SEARCH BY NAME
		@GetMapping("/searchbyname")
		public Map<String, Object> searchbyname(@RequestParam("keyword") String name) {
		    List<Doctor> doctorList = doctorservice.searchByName(name);
		    
		    Map<String, Object> response = new HashMap<>();
		    response.put("results", doctorList); // frontend expects `results` key
		    return response;
		}
}
