package com.example.demo.DTO;

public class SaleCalculationDTO {
    private Double total_paid;
    private Double balance;
    private Double freight_charges;
    private Double sub_total;
    private Double total_gst;
    private Double grand_total;
    private Long id;
    private Long customer;
    private Long doctor;
    private Long salesman;
    private Double bill_discount;
    private Double round_off;
    
    
    
    
	public Double getTotal_paid() {
		return total_paid;
	}
	public Double getBalance() {
		return balance;
	}
	public Double getFreight_charges() {
		return freight_charges;
	}
	public Double getSub_total() {
		return sub_total;
	}
	public Double getTotal_gst() {
		return total_gst;
	}
	public Double getGrand_total() {
		return grand_total;
	}
	public void setTotal_paid(Double total_paid) {
		this.total_paid = total_paid;
	}
	public void setBalance(Double balance) {
		this.balance = balance;
	}
	public void setFreight_charges(Double freight_charges) {
		this.freight_charges = freight_charges;
	}
	public void setSub_total(Double sub_total) {
		this.sub_total = sub_total;
	}
	public void setTotal_gst(Double total_gst) {
		this.total_gst = total_gst;
	}
	public void setGrand_total(Double grand_total) {
		this.grand_total = grand_total;
	}
	public Long getId() {
		return id;
	}
	public Long getCustomer() {
		return customer;
	}
	public Long getDoctor() {
		return doctor;
	}
	public Long getSalesman() {
		return salesman;
	}
	public Double getBill_discount() {
		return bill_discount;
	}
	public Double getRound_off() {
		return round_off;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public void setCustomer(Long customer) {
		this.customer = customer;
	}
	public void setDoctor(Long doctor) {
		this.doctor = doctor;
	}
	public void setSalesman(Long salesman) {
		this.salesman = salesman;
	}
	public void setBill_discount(Double bill_discount) {
		this.bill_discount = bill_discount;
	}
	public void setRound_off(Double round_off) {
		this.round_off = round_off;
	}    
}
