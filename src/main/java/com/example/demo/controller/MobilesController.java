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

import com.example.demo.model.Mobiles;
import com.example.demo.service.MobilesService;

@RestController
@RequestMapping("/mobiles")
public class MobilesController {
	
	  @Autowired
	  private MobilesService service;

	  @GetMapping
	  public List<Mobiles> getAll() {
	    return service.getAll();
	  }
	  @PostMapping
	  public Mobiles save(@RequestBody Mobiles Mobiles) {
	    return service.save(Mobiles);
	  }  
	  @PutMapping("/{id}")
	  public Mobiles update(@PathVariable("id") Long id,@RequestBody Mobiles Mobiles) {
		  Mobiles.setId(id);
	    return service.save(Mobiles);
	  }
	  @DeleteMapping("/{id}")
	  public void delete(@PathVariable("id") Long id) {
	    service.delete(id);
	  }

}