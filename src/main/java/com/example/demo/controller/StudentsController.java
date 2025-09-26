package com.example.demo.controller;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.StudentsDTO;
import com.example.demo.DTO.StudentsResponseDTO;
import com.example.demo.model.*;
import com.example.demo.service.*;

@RestController
@RequestMapping("/students-list")
public class StudentsController {

    @Autowired
    private StudentsService studentsService;

    @PostMapping("/create")
    public Students createStudent(@RequestBody StudentsDTO studentsDTO) {
        return studentsService.createStdentmarksmemo(studentsDTO);
    }
    @GetMapping
    public List<StudentsResponseDTO> getAllStudents() {
        return studentsService.getAllStudents();
    }
    
    @GetMapping("/hallticket/{hallticketNo}")
    public List<StudentsResponseDTO> getStudentsByHallticketNo(@PathVariable("hallticketNo") long hallticketNo) {
        return studentsService.getStudentsByHallticketNo(hallticketNo);
    }

    @GetMapping("/{id}")
    public Optional<Students> getStudentsById(@PathVariable("id") Long id) {
        return studentsService.getStudentsById(id);
    }
    @DeleteMapping("/{id}")
    public void deleteStudents(@PathVariable("id") Long id) {
    	studentsService.deleteStudents(id);
    }
}
