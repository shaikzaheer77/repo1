package com.example.demo.model;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "SALES")
public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    @ManyToOne
    @JoinColumn(name = "customer_id", referencedColumnName = "id")
    private Customer customer;

    @ManyToOne
    private Doctor doctor;

    private String payment_mode;
    private LocalDate payment_date;
    
    @Column(unique = true)
    private String invoiceNumber;

    private Double freight_charges;
    
    
    private Double bill_discount;
    private Double round_off;
    private Double total_paid;
    private Double balance;

    private Double subTotal;
    private Double totalGst;
    private Double grandTotal;
    
    @Column(name = "total_cgst")
    private Double totalCgst;

    @Column(name = "total_sgst")
    private Double totalSgst;

    @Column(name = "total_igst")
    private Double totalIgst;

    @OneToMany(mappedBy = "sale", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<SaleItem> items;
    
    @ManyToOne
    @JoinColumn(name = "salesman_id")
    private Salesman salesman;

	public Long getId() {
		return id;
	}

	public LocalDate getDate() {
		return date;
	}

	public Customer getCustomer() {
		return customer;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public String getPayment_mode() {
		return payment_mode;
	}

	public LocalDate getPayment_date() {
		return payment_date;
	}
	
	

	public Double getTotalCgst() {
		return totalCgst;
	}

	public Double getTotalSgst() {
		return totalSgst;
	}

	public Double getTotalIgst() {
		return totalIgst;
	}

	public void setTotalCgst(Double totalCgst) {
		this.totalCgst = totalCgst;
	}

	public void setTotalSgst(Double totalSgst) {
		this.totalSgst = totalSgst;
	}

	public void setTotalIgst(Double totalIgst) {
		this.totalIgst = totalIgst;
	}

	public Double getFreight_charges() {
		return freight_charges;
	}

	public Double getBill_discount() {
		return bill_discount;
	}

	
	
	public Double getRound_off() {
		return round_off;
	}

	public Double getTotal_paid() {
		return total_paid;
	}

	public Double getBalance() {
		return balance;
	}

	public Double getSubTotal() {
		return subTotal;
	}

	public Double getTotalGst() {
		return totalGst;
	}

	public Double getGrandTotal() {
		return grandTotal;
	}

	public List<SaleItem> getItems() {
		return items;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}

	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}

	public void setPayment_date(LocalDate payment_date) {
		this.payment_date = payment_date;
	}

	public void setFreight_charges(Double freight_charges) {
		this.freight_charges = freight_charges;
	}

	public void setBill_discount(Double bill_discount) {
		this.bill_discount = bill_discount;
	}

	public void setRound_off(Double round_off) {
		this.round_off = round_off;
	}

	public void setTotal_paid(Double total_paid) {
		this.total_paid = total_paid;
	}

	public void setBalance(Double balance) {
		this.balance = balance;
	}

	public void setSubTotal(Double subTotal) {
		this.subTotal = subTotal;
	}

	public void setTotalGst(Double totalGst) {
		this.totalGst = totalGst;
	}

	public void setGrandTotal(Double grandTotal) {
		this.grandTotal = grandTotal;
	}

	public void setItems(List<SaleItem> items) {
		this.items = items;
	}

	public Salesman getSalesman() {
		return salesman;
	}

	public void setSalesman(Salesman salesman) {
		this.salesman = salesman;
	}

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}
	
	
	
	
	
    
    
}
