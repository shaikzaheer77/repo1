package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.WorkType;
import com.example.demo.repository.WorkTypeRepository;

@RestController
@RequestMapping("/worktypes")
@CrossOrigin(origins = "http://localhost:3000")

public class WorkTypeController {

    @Autowired
    private WorkTypeRepository workTypeRepository;

    @GetMapping
    public List<WorkType> getWorkTypes() {
        return workTypeRepository.findAll();
    }

    @PostMapping
    public WorkType addWorkType(@RequestBody WorkType type) {
        return workTypeRepository.save(type);
    }
    
}
