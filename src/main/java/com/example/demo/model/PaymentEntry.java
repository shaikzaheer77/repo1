package com.example.demo.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class PaymentEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String mode;
    private double amount;
    private LocalDate paymentDate;
    

//    @ManyToOne  // ✅ CORRECT
//    @JoinColumn(name = "supplier_id") // optional: FK column name
//    private Supplier supplier;
//    
//    @ManyToOne
//    @JoinColumn(name = "supplier_id")
//    private Supplier supplier;


	
	public Long getId() {
		return id;
	}

	public String getMode() {
		return mode;
	}

	public double getAmount() {
		return amount;
	}

	public LocalDate getPaymentDate() {
		return paymentDate;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public void setPaymentDate(LocalDate paymentDate) {
		this.paymentDate = paymentDate;
	}

//	public Supplier getSupplier() {
//		return supplier;
//	}
//
//	public void setSupplier(Supplier supplier) {
//		this.supplier = supplier;
//	}

}
