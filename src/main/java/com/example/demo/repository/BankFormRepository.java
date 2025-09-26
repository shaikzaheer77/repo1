package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.BankForm;

public interface BankFormRepository extends JpaRepository<BankForm, Long> {
}
