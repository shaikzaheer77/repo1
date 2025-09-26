package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Workers;
import com.example.demo.repository.WorkersRepository;

@Service
public class WorkersService {

    @Autowired
    private WorkersRepository workersRepository;

    public List<Workers> getAll() {
        return workersRepository.findAll();
    }

    public Optional<Workers> getById(Long id) {
        return workersRepository.findById(id);
    }

    public Workers save(Workers workers) {
        return workersRepository.save(workers);
    }

    public void delete(Long id) {
        workersRepository.deleteById(id);
    }
}

