package com.example.demo.DTO;

import java.time.LocalDate;

public class PaymentEntryDTO {


	    private Long id;
	    private String mode;
	    private double amount;
	    private LocalDate paymentDate;

	    private Long supplierId;
	    private String supplierName;

	    
	    // Constructors
	    public PaymentEntryDTO() {}
	    public PaymentEntryDTO(Long id, String mode, double amount, LocalDate paymentDate,
	                           Long supplierId, String supplierName) {
	        this.id = id;
	        this.mode = mode;
	        this.amount = amount;
	        this.paymentDate = paymentDate;
	        this.supplierId = supplierId;
	        this.supplierName = supplierName;
	    }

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

		public Long getSupplierId() {
			return supplierId;
		}

		public String getSupplierName() {
			return supplierName;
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

		public void setSupplierId(Long supplierId) {
			this.supplierId = supplierId;
		}

		public void setSupplierName(String supplierName) {
			this.supplierName = supplierName;
		}


	    
	}

