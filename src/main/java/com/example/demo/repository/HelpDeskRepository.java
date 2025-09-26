package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.HelpDesk;

public interface HelpDeskRepository extends JpaRepository<HelpDesk,Long>{

}
