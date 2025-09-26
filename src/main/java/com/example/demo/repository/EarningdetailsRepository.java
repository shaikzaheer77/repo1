package com.example.demo.repository;


import com.example.demo.model.Earningdetails;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EarningdetailsRepository extends JpaRepository<Earningdetails, Long> {

}
