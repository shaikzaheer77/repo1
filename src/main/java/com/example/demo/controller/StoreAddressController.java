package com.example.demo.controller;

import com.example.demo.model.StoreAddress;
import com.example.demo.service.StoreAddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/storeaddress") // matches frontend's fetch URL
@CrossOrigin(origins = "http://localhost:3000")
public class StoreAddressController {

    @Autowired
    private StoreAddressService storeAddressService;

    @GetMapping("/get_address")
    public StoreAddress getAddressData() {
        return storeAddressService.getStoreAddress();
    }

    @PostMapping("/save_address_data/")
    public StoreAddress saveAddressData(@RequestBody StoreAddress address) {
        return storeAddressService.saveOrUpdate(address);
    }
}
