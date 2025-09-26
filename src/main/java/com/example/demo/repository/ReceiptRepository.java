package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Receipt;
import com.example.demo.model.Receipts;

public  interface ReceiptRepository extends  JpaRepository<Receipt, Long> {
	Receipt findTopByOrderByIdDesc();

	Receipts save(Receipts receipt);
}
