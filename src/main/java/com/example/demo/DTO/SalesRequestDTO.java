package com.example.demo.DTO;

import java.util.List;

public class SalesRequestDTO {

    public String invoice_no;
    public Long customer;
    public Long doctor;
    public Long cashier;
    public Long salesman;
    public String payment_mode;
    public String paymentdate;
    private Double total_paid; // ✅ wrapper type

    public List<SalesItemRequestDTO> items;
	public String getInvoice_no() {
		return invoice_no;
	}
	public Long getCustomer() {
		return customer;
	}
	public Long getDoctor() {
		return doctor;
	}
	public Long getCashier() {
		return cashier;
	}
	public Long getSalesman() {
		return salesman;
	}
	public String getPayment_mode() {
		return payment_mode;
	}
	public String getPaymentdate() {
		return paymentdate;
	}
	public Double getTotal_paid() {
		return total_paid;
	}
	public List<SalesItemRequestDTO> getItems() {
		return items;
	}
	public void setInvoice_no(String invoice_no) {
		this.invoice_no = invoice_no;
	}
	public void setCustomer(Long customer) {
		this.customer = customer;
	}
	public void setDoctor(Long doctor) {
		this.doctor = doctor;
	}
	public void setCashier(Long cashier) {
		this.cashier = cashier;
	}
	public void setSalesman(Long salesman) {
		this.salesman = salesman;
	}
	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}
	public void setPaymentdate(String paymentdate) {
		this.paymentdate = paymentdate;
	}
	public void setTotal_paid(Double total_paid) {
		this.total_paid = total_paid;
	}
	public void setItems(List<SalesItemRequestDTO> items) {
		this.items = items;
	}
    
    
}
