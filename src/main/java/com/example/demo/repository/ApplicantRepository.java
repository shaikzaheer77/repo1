package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Applicant;

public interface ApplicantRepository extends JpaRepository<Applicant, Long>{

	Optional<Applicant> findByHallticketNo(Long hallticketNo);


	boolean existsByHallticketNo(Long hallticketNo);
}
