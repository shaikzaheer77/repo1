package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Mobiles;
import com.example.demo.repository.MobilesRepository;

@Service
public class MobilesService {

    @Autowired
    private MobilesRepository mobilesRepository;

    public List<Mobiles> getAll() {
        return mobilesRepository.findAll();
    }

    public Optional<Mobiles> getById(Long id) {
        return mobilesRepository.findById(id);
    }

    public Mobiles save(Mobiles mobiles) {
        return mobilesRepository.save(mobiles);
    }

    public void delete(Long id) {
        mobilesRepository.deleteById(id);
    }
}
