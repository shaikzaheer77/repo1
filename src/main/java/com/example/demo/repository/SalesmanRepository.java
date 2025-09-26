package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.DTO.SalesmanDTO;
import com.example.demo.model.Salesman;

public interface SalesmanRepository extends JpaRepository<Salesman,Long>{
	
	
    @Query("SELECT s FROM Salesman s WHERE LOWER(s.salesman) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Salesman> searchByName(@Param("keyword") String keyword);

}
