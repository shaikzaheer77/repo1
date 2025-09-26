package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Doctor;
import com.example.demo.repository.DoctorRepository;

@Service
public class DoctorService {

	@Autowired
	private DoctorRepository doctorepository;
	
	//ADD Doctor
	public Doctor createdoctor(Doctor doctor) {
		return doctorepository.save(doctor);
	}
	
	//GET Doctor BY ID
	public Optional<Doctor> getdoctorbyId(Long Id) {
	    return 	doctorepository.findById(Id);
	}
	
	//GET ALL Doctor
	public List<Doctor> getalldoctors() {
		return doctorepository.findAll();
	}
	
	//DELETE Doctor BY ID
	
	public void deletedoctorbyId(Long Id) {
		doctorepository.deleteById(Id);
	}
	
	public List<Doctor> searchByName( String name) {
		return doctorepository.searchByName(name);
	}
	
	//UPDATE Doctor
	
	public Doctor updatesdoctor(Doctor updateddoctor,Long Id) {
		Optional<Doctor> optionaldoctor = doctorepository.findById(Id);
		if(optionaldoctor.isPresent()) {
			Doctor existingdoctor = optionaldoctor.get();
			existingdoctor.setName(updateddoctor.getName());
			existingdoctor.setMobile(updateddoctor.getMobile());
			existingdoctor.setSpecialization(updateddoctor.getSpecialization());
		
			
			return doctorepository.save(existingdoctor);
		}else {
			throw new RuntimeException("Doctor not found with the id :" + Id);
		}
	}
}

