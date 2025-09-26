package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.*;
import com.example.demo.repository.ItemsRepository;
import com.example.demo.repository.ProductRepository;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepository productrepository;

	
    @Autowired
    private ItemsRepository itemsRepository;
    
    public Product createProduct(Product product) {
    	Product savedProduct = productrepository.save(product);
    	return savedProduct;
    }
    
    
    public List<Product> getAllProduct() {
        return productrepository.findAll();
    }
    
    public Product updateproduct(Product product) {
    	Product updatedproduct = productrepository.save(product);
    	return updatedproduct;
    }
    
    public Optional<Product> getProductById(Long id) {
        return productrepository.findById(id);
    }
    
    public void deleteproduct(Long id) {
    	productrepository.deleteById(id);
    }
}
