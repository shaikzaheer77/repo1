package com.example.demo.DTO;

import java.time.LocalDate;

import com.example.demo.model.Customer;
import com.example.demo.model.Receipts;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class ReceiptsDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String transaction_no;
    private LocalDate transaction_date;
    private String payment_mode;
    private double Amount;
    private String payment_mode_details;
    private String remarks;
	public Long getId() {
		return id;
	}
	public String getTransaction_no() {
		return transaction_no;
	}
	public LocalDate getTransaction_date() {
		return transaction_date;
	}
	public String getPayment_mode() {
		return payment_mode;
	}
	public double getAmount() {
		return Amount;
	}
	public String getPayment_mode_details() {
		return payment_mode_details;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public void setTransaction_no(String transaction_no) {
		this.transaction_no = transaction_no;
	}
	public void setTransaction_date(LocalDate transaction_date) {
		this.transaction_date = transaction_date;
	}
	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}
	public void setAmount(double amount) {
		Amount = amount;
	}
	public void setPayment_mode_details(String payment_mode_details) {
		this.payment_mode_details = payment_mode_details;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
    

    
    
}