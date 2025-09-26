package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.*;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.ProductService;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/products")
public class ProductController {
	
	@Autowired
	public ProductService productservice;
	
	@Autowired
	public ProductRepository productrepository;
	
@PostMapping("/add")
public Product createProduct(@RequestBody Product product) {
	Product createdProduct = productservice.createProduct(product);
    return createdProduct;
}

@GetMapping
public List<Product> getAllProduct() {
    return productservice.getAllProduct();
}

@GetMapping("/{id}")
public Optional<Product> getProductById(@PathVariable("id") Long id) {
    return productservice.getProductById(id);
}

@DeleteMapping("/{id}")
public void deleteProduct(@PathVariable("id") Long id) {
	productservice.deleteproduct(id);
}
}
