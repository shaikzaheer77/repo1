package com.example.demo.controller;

import java.util.List;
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

import com.example.demo.model.Cars;
import com.example.demo.service.CarsService;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/cars")
public class CarsController {
	
	  @Autowired
	  private CarsService service;

	
	  @GetMapping
	  public List<Cars> getAll() {
	    return service.getAll();
	  }
	  
	  @PostMapping
	  public Cars save(@RequestBody Cars Cars) {
		  System.out.println("data = "+ Cars);
	    return service.save(Cars);
	  }  
	  @PutMapping("/{id}")
	  public Cars update(@PathVariable("id") Long id,@RequestBody Cars Cars) {
		  Cars.setId(id);
	    return service.save(Cars);
	  }
	  
	  @DeleteMapping("/{id}")
	  public void delete(@PathVariable("id") Long id) {
	    service.delete(id);
	  }

}
