package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Salesman;
import com.example.demo.repository.SalesmanRepository;

@Service
public class SalesmanService {

	@Autowired
	private SalesmanRepository salesmanrepository;
	
	//ADD SALESMAN
	public Salesman createSalesman(Salesman salesman) {
		return salesmanrepository.save(salesman);
	}
	
	//GET SALESMAN BY ID
	public Optional<Salesman> getsalesmanbyId(Long Id) {
	    return 	salesmanrepository.findById(Id);
	}
	
	//GET ALL SALESMAN
	public List<Salesman> getallsalesman() {
		return salesmanrepository.findAll();
	}
	
	//DELETE SALESMAN BY ID
	
	public void deletesalesmanbyId(Long Id) {
		salesmanrepository.deleteById(Id);
	}
	
	//UPDATE SALESMAN
	
	public Salesman updatesalesman(Salesman updatedsalesman,Long Id) {
		Optional<Salesman> optionalSalesman = salesmanrepository.findById(Id);
		if(optionalSalesman.isPresent()) {
			Salesman existingsalesman = optionalSalesman.get();
			existingsalesman.setsalesman(updatedsalesman.getsalesman());
			existingsalesman.setMobile(updatedsalesman.getMobile());
			existingsalesman.setEmail(updatedsalesman.getEmail());
			
			return salesmanrepository.save(existingsalesman);
		}else {
			throw new RuntimeException("Sales not found with the id :" + Id);
		}
	}
}
