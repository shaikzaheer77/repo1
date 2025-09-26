package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.SalesmanDTO;
import com.example.demo.model.Salesman;
import com.example.demo.repository.SalesmanRepository;
import com.example.demo.service.SalesmanService;

@RestController
@RequestMapping("/salesman")
public class SalesmanController {
	
	@Autowired
	private SalesmanService salesmanservice;
	
	@Autowired
	private SalesmanRepository salesmanrepository;
	
	//ADD SALESMAN
	
	@PostMapping("/post")
	public Salesman createsalesman(@RequestBody Salesman salesman) {
		 return salesmanservice.createSalesman(salesman);
	}
	
    @GetMapping("/getbyId/{id}")
    public ResponseEntity<SalesmanDTO> getSalesmanById(@PathVariable("id") Long id) {
        return salesmanservice.getsalesmanbyId(id)
                .map(SalesmanDTO::new)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
	//GET SALESMAN BY ID
	@GetMapping("/getallsalesman")
	public List<Salesman> Getallsalesman(){
		return salesmanservice.getallsalesman();
	}
	
	//DELETE SALESMAN BY ID
	@DeleteMapping("/deletebyId/{id}")
	public void deletebyId(@PathVariable("id") Long Id) {
            salesmanservice.deletesalesmanbyId(Id);
	}
	
	//UPDATE SALESMAN
	
	@PutMapping("/updatesalesman/{id}")
	public Salesman updatesalesman(@RequestBody Salesman salesman,@PathVariable("id") Long Id) {
		return salesmanservice.updatesalesman(salesman, Id);
	}
	
	@GetMapping("/searchbyname")
	public List<SalesmanDTO> searchSalesmanByName(@RequestParam("keyword") String keyword) {
	    return salesmanrepository.searchByName(keyword)
	                             .stream()
	                             .map(SalesmanDTO::new)
	                             .toList();
	}


}
