package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.DTO.StudentsDTO;
import com.example.demo.model.Students;

public  interface StudentsRepository extends  JpaRepository<Students, Long> {

	List<Students> findByHallticketno(long hallticketno);

}

