package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Cricketers;
import com.example.demo.repository.CricketersRepository;

@Service
public class CricketersService {

    @Autowired
    private CricketersRepository cricketersRepository;

    public List<Cricketers> getAll() {
        return cricketersRepository.findAll();
    }

    public Optional<Cricketers> getById(Long id) {
        return cricketersRepository.findById(id);
    }

    public Cricketers save(Cricketers cricketers) {
        return cricketersRepository.save(cricketers);
    }

    public void delete(Long id) {
        cricketersRepository.deleteById(id);
    }
}
