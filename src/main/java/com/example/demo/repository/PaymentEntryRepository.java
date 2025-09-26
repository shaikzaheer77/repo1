package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.PaymentEntry;

public interface PaymentEntryRepository extends JpaRepository<PaymentEntry,Long> {

}
