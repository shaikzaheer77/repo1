package com.example.demo.controller;
  
import com.example.demo.model.Workers;
import com.example.demo.service.WorkersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/workers")
public class Workerscontroller {

  @Autowired
  private WorkersService service;

  @GetMapping
  public List<Workers> getAll() {
    return service.getAll();
  }

  @GetMapping("/{id}")
  public Optional<Workers> getById(@PathVariable("id") Long id) {
    return service .getById(id);
  }

  @PostMapping
  public Workers save(@RequestBody Workers student) {
    return service.save(student);
  }       

  @PutMapping("/{id}")
  public Workers update(@PathVariable("id") Long id,@RequestBody Workers employee) {
	  employee.setId(id);
    return service.save(employee);
  }

  @DeleteMapping("/{id}")
  public void delete(@PathVariable("id") Long id) {
    service.delete(id);
  }
}