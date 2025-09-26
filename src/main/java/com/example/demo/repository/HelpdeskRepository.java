package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Helpdesk;

public interface HelpdeskRepository extends JpaRepository<Helpdesk, Long> {

}
