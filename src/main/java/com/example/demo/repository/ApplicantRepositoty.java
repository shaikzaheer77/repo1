package com.example.demo.repository;

import com.example.demo.model.Applicant;
import com.example.demo.model.Student;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicantRepositoty extends JpaRepository<Student, Long> {

}
