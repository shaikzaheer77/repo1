package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.CartItem;
import com.example.demo.model.Receipt;

public  interface ItemsRepository extends  JpaRepository<CartItem, Long> {
	CartItem findTopByOrderByIdDesc();

}

