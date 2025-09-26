package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Receipts;

public interface ReceiptsRepository extends JpaRepository<Receipts,Long>{

}
