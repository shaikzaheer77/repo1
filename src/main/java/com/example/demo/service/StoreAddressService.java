package com.example.demo.service;

import com.example.demo.model.StoreAddress;
import com.example.demo.repository.StoreAddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StoreAddressService {

    @Autowired
    private StoreAddressRepository repo;
    

    // Get store address (we assume only 1 row)
//    public StoreAddress getStoreAddress() {
//        return repo.findById(1L).orElse(null);  // Always returns ID 1
//    }

    // Save or update
    public StoreAddress saveOrUpdate(StoreAddress address) {
        address.setId(1L); // ensure single row
        return repo.save(address);
    }
    
    public StoreAddress getStoreAddress() {
        return repo.findAll().stream().findFirst().orElse(null);
    }
}
