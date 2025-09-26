package com.example.demo.DTO;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PurchaseItemDTO {

	private Long id;
	
	
	@JsonProperty("product")
	private Long product;

	private Integer quantity;
	private Integer free_quantity;
	private BigDecimal purchase_rate;
	private Integer mrp;
	private String main_unit;
	private String hsn_code;
	private String batch_no;
	private BigDecimal cgst_percentage;
	private BigDecimal sgst_percentage;
	private BigDecimal igst_percentage;
	private LocalDate mfg_date;
	private LocalDate exp_date;
	private BigDecimal discount_percentage;
	private BigDecimal discount_amount;
	private String product_name;
	private BigDecimal itemTotal;	
	
	public Long getId() {
		return id;
	}
	public Long getProduct() {
		return product;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public Integer getFree_quantity() {
		return free_quantity;
	}
	public BigDecimal getPurchase_rate() {
		return purchase_rate;
	}
	public Integer getMrp() {
		return mrp;
	}
	public String getMain_unit() {
		return main_unit;
	}
	public String getHsn_code() {
		return hsn_code;
	}
	public String getBatch_no() {
		return batch_no;
	}
	public BigDecimal getCgst_percentage() {
		return cgst_percentage;
	}
	
	
	public BigDecimal getItemTotal() {
		return itemTotal;
	}
	public void setItemTotal(BigDecimal itemTotal) {
		this.itemTotal = itemTotal;
	}
	public BigDecimal getSgst_percentage() {
		return sgst_percentage;
	}
	public BigDecimal getIgst_percentage() {
		return igst_percentage;
	}
	public LocalDate getMfg_date() {
		return mfg_date;
	}
	public LocalDate getExp_date() {
		return exp_date;
	}
	public BigDecimal getDiscount_percentage() {
		return discount_percentage;
	}
	
	
	
	public BigDecimal getDiscount_amount() {
		return discount_amount;
	}
	public String getProduct_name() {
		return product_name;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public void setProduct(Long product) {
		this.product = product;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public void setFree_quantity(Integer free_quantity) {
		this.free_quantity = free_quantity;
	}
	public void setPurchase_rate(BigDecimal purchase_rate) {
		this.purchase_rate = purchase_rate;
	}
	
	
	public void setMrp(Integer mrp) {
		this.mrp = mrp;
	}
	public void setMain_unit(String main_unit) {
		this.main_unit = main_unit;
	}
	public void setHsn_code(String hsn_code) {
		this.hsn_code = hsn_code;
	}
	public void setBatch_no(String batch_no) {
		this.batch_no = batch_no;
	}
	public void setCgst_percentage(BigDecimal cgst_percentage) {
		this.cgst_percentage = cgst_percentage;
	}
	public void setSgst_percentage(BigDecimal sgst_percentage) {
		this.sgst_percentage = sgst_percentage;
	}
	public void setIgst_percentage(BigDecimal igst_percentage) {
		this.igst_percentage = igst_percentage;
	}
	public void setMfg_date(LocalDate mfg_date) {
		this.mfg_date = mfg_date;
	}
	public void setExp_date(LocalDate exp_date) {
		this.exp_date = exp_date;
	}
	public void setDiscount_percentage(BigDecimal discount_percentage) {
		this.discount_percentage = discount_percentage;
	}
	public void setDiscount_amount(BigDecimal discount_amount) {
		this.discount_amount = discount_amount;
	}
	public void setProduct_name(String product_name) {
		this.product_name = product_name;
	} 
	
}