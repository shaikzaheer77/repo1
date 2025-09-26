package com.example.demo.model;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "SALE_ITEMS")
public class SaleItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JsonBackReference
    private Sale sale;

    @ManyToOne
    private Products product;

    private String hsn_code;
    private String batch_no;
    private String unit;

    private LocalDate mfg_date;
    private LocalDate exp_date;

    private int quantity;
    private Integer free_quantity;

    private double price_per_unit;
    private double mrp;

    private Double discount_percentage;
    private Double discount_amount;

    private Double cgst_percentage;
    private Double cgst_amount;

    private Double sgst_percentage;
    private Double sgst_amount;

    private Double igst_percentage;
    private Double igst_amount;
    private Double itemTotal;
    
	public Long getId() {
		return id;
	}
	public Sale getSale() {
		return sale;
	}
	public Products getProduct() {
		return product;
	}
	public String getHsn_code() {
		return hsn_code;
	}
	public String getBatch_no() {
		return batch_no;
	}
	public String getUnit() {
		return unit;
	}
	public LocalDate getMfg_date() {
		return mfg_date;
	}
	public LocalDate getExp_date() {
		return exp_date;
	}
	
	public Double getItemTotal() {
		return itemTotal;
	}
	public void setItemTotal(Double itemTotal) {
		this.itemTotal = itemTotal;
	}
	public int getQuantity() {
		return quantity;
	}
	public Integer getFree_quantity() {
		return free_quantity;
	}
	public double getPrice_per_unit() {
		return price_per_unit;
	}
	public double getMrp() {
		return mrp;
	}
	public Double getDiscount_percentage() {
		return discount_percentage;
	}
	public Double getDiscount_amount() {
		return discount_amount;
	}
	public Double getCgst_percentage() {
		return cgst_percentage;
	}
	public Double getCgst_amount() {
		return cgst_amount;
	}
	public Double getSgst_percentage() {
		return sgst_percentage;
	}
	public Double getSgst_amount() {
		return sgst_amount;
	}
	public Double getIgst_percentage() {
		return igst_percentage;
	}
	public Double getIgst_amount() {
		return igst_amount;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public void setSale(Sale sale) {
		this.sale = sale;
	}
	public void setProduct(Products product) {
		this.product = product;
	}
	public void setHsn_code(String hsn_code) {
		this.hsn_code = hsn_code;
	}
	public void setBatch_no(String batch_no) {
		this.batch_no = batch_no;
	}
	public void setUnit(String unit) {
		this.unit = unit;
	}
	public void setMfg_date(LocalDate localDate) {
		this.mfg_date = localDate;
	}
	public void setExp_date(LocalDate exp_date) {
		this.exp_date = exp_date;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public void setFree_quantity(Integer free_quantity) {
		this.free_quantity = free_quantity;
	}
	public void setPrice_per_unit(double price_per_unit) {
		this.price_per_unit = price_per_unit;
	}
	public void setMrp(double mrp) {
		this.mrp = mrp;
	}
	public void setDiscount_percentage(Double discount_percentage) {
		this.discount_percentage = discount_percentage;
	}
	public void setDiscount_amount(Double discount_amount) {
		this.discount_amount = discount_amount;
	}
	public void setCgst_percentage(Double cgst_percentage) {
		this.cgst_percentage = cgst_percentage;
	}
	public void setCgst_amount(Double cgst_amount) {
		this.cgst_amount = cgst_amount;
	}
	public void setSgst_percentage(Double sgst_percentage) {
		this.sgst_percentage = sgst_percentage;
	}
	public void setSgst_amount(Double sgst_amount) {
		this.sgst_amount = sgst_amount;
	}
	public void setIgst_percentage(Double igst_percentage) {
		this.igst_percentage = igst_percentage;
	}
	public void setIgst_amount(Double igst_amount) {
		this.igst_amount = igst_amount;
	}
    
    
}
