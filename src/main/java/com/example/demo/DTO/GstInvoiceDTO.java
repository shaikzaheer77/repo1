package com.example.demo.DTO;

import java.time.LocalDate;

public class GstInvoiceDTO {
    private String invoiceNumber;
    private LocalDate date;
    private String customerName;
    private double cgstAmount;
    private double sgstAmount;
    private double igstAmount;
    private double taxableAmount;
    private double totalAmount;
    private String CustomerGSTIN; 
    private String supplyType;
    private String invoiceType;

    
	public String getInvoiceNumber() {
		return invoiceNumber;
	}
	public LocalDate getDate() {
		return date;
	}
	public String getCustomerName() {
		return customerName;
	}
	public double getCgstAmount() {
		return cgstAmount;
	}
	public double getSgstAmount() {
		return sgstAmount;
	}
	public double getIgstAmount() {
		return igstAmount;
	}
	public double getTaxableAmount() {
		return taxableAmount;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public void setCgstAmount(double cgstAmount) {
		this.cgstAmount = cgstAmount;
	}
	public void setSgstAmount(double sgstAmount) {
		this.sgstAmount = sgstAmount;
	}
	public void setIgstAmount(double igstAmount) {
		this.igstAmount = igstAmount;
	}
	public void setTaxableAmount(double taxableAmount) {
		this.taxableAmount = taxableAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getCustomerGSTIN() {
		return CustomerGSTIN;
	}
	public void setCustomerGSTIN(String customerGSTIN) {
		CustomerGSTIN = customerGSTIN;
	}
	public String getSupplyType() {
		return supplyType;
	}
	public void setSupplyType(String supplyType) {
		this.supplyType = supplyType;
	}
	public String getInvoiceType() {
		return invoiceType;
	}
	public void setInvoiceType(String invoiceType) {
		this.invoiceType = invoiceType;
	}
	
	
    
}
