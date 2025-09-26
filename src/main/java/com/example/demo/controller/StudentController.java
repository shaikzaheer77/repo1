package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {

  @Autowired
  private StudentService service;

  @GetMapping
  public List<Student> getAll() {
    return service.getAll();
  }

  @GetMapping("/{id}")
  public Optional<Student> getById(@PathVariable("id") Long id) {
    return service.getById(id);
  }

  @PostMapping 
  public Student save(@RequestBody Student student) {
    return service.save(student);
  }

  @DeleteMapping("/{id}")
  public void delete(@PathVariable("id") Long id) {
    service.delete(id);
  }
}
