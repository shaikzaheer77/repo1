package com.example.demo.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Cricketers;
import com.example.demo.service.CricketersService;

@RestController
@RequestMapping("/cricketers")
public class CricketersController {
	
	  @Autowired
	  private CricketersService service;

	  @GetMapping
	  public List<Cricketers> getAll() {
	    return service.getAll();
	  }
	  @PostMapping
	  public Cricketers save(@RequestBody Cricketers Cricketers) {
	    return service.save(Cricketers);
	  }  
	  @PutMapping("/{id}")
	  public Cricketers update(@PathVariable("id") Long id,@RequestBody Cricketers Cricketers) {
		  Cricketers.setId(id);
	    return service.save(Cricketers);
	  }
	  @DeleteMapping("/{id}")
	  public void delete(@PathVariable("id") Long id) {
	    service.delete(id);
	  }

}
