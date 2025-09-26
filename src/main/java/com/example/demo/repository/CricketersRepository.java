package com.example.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Cricketers;


public interface CricketersRepository extends  JpaRepository<Cricketers, Long> {

}
