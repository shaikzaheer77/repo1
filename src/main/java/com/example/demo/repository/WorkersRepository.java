package com.example.demo.repository;

import com.example.demo.model.Workers;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkersRepository extends JpaRepository<Workers, Long> {
	
}