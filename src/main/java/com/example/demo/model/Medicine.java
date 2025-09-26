package com.example.demo.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Medicine {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String batchNo;
    private String manufacturer;
    private String composition;
    private String type; // tablet, syrup, injection etc.
    private LocalDate expiryDate;
    private int stock;
    private double price;
	public Long getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getBatchNo() {
		return batchNo;
	}
	public String getManufacturer() {
		return manufacturer;
	}
	public String getComposition() {
		return composition;
	}
	public String getType() {
		return type;
	}
	public LocalDate getExpiryDate() {
		return expiryDate;
	}
	public int getStock() {
		return stock;
	}
	public double getPrice() {
		return price;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}
	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}
	public void setComposition(String composition) {
		this.composition = composition;
	}
	public void setType(String type) {
		this.type = type;
	}
	public void setExpiryDate(LocalDate expiryDate) {
		this.expiryDate = expiryDate;
	}
	public void setStock(int stock) {
		this.stock = stock;
	}
	public void setPrice(double price) {
		this.price = price;
	}
    
    

}
