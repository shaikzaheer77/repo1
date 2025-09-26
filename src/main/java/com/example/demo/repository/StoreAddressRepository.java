package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.StoreAddress;

public interface StoreAddressRepository extends JpaRepository<StoreAddress, Long> {

	StoreAddress findFirstByOrderByIdAsc();
}
