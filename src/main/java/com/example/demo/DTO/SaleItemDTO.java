//package com.example.demo.DTO;
//
//import com.fasterxml.jackson.annotation.JsonInclude;
//
//@JsonInclude(JsonInclude.Include.NON_NULL)
//public class SaleItemDTO {
//    private Long id;
//    private Long product; // Only ID from frontend
//    private String hsn_code;
//    private String batch_no;
//    private String unit;
//
//    private String mfg_date;
//    private String exp_date;
//
//    private int quantity;
//    private String free_quantity;
//
//    private double price_per_unit;
//    private double mrp;
//
//    private Double discount_percentage;
//    private Double discount_amount;
//
//    private Double cgst_percentage;
//    private Double cgst_amount;
//
//    private Double sgst_percentage;
//    private Double sgst_amount;
//
//    private Double igst_percentage;
//    private Double igst_amount;
//	public Long getId() {
//		return id;
//	}
//	public Long getProduct() {
//		return product;
//	}
//	public String getHsn_code() {
//		return hsn_code;
//	}
//	public String getBatch_no() {
//		return batch_no;
//	}
//	public String getUnit() {
//		return unit;
//	}
//	public String getMfg_date() {
//		return mfg_date;
//	}
//	public String getExp_date() {
//		return exp_date;
//	}
//	public int getQuantity() {
//		return quantity;
//	}
//	public String getFree_quantity() {
//		return free_quantity;
//	}
//	public double getPrice_per_unit() {
//		return price_per_unit;
//	}
//	public double getMrp() {
//		return mrp;
//	}
//	public Double getDiscount_percentage() {
//		return discount_percentage;
//	}
//	public Double getDiscount_amount() {
//		return discount_amount;
//	}
//	public Double getCgst_percentage() {
//		return cgst_percentage;
//	}
//	public Double getCgst_amount() {
//		return cgst_amount;
//	}
//	public Double getSgst_percentage() {
//		return sgst_percentage;
//	}
//	public Double getSgst_amount() {
//		return sgst_amount;
//	}
//	public Double getIgst_percentage() {
//		return igst_percentage;
//	}
//	
//	
//	public Double getIgst_amount() {
//		return igst_amount;
//	}
//	public void setId(Long id) {
//		this.id = id;
//	}
//	public void setProduct(Long product) {
//		this.product = product;
//	}
//	public void setHsn_code(String hsn_code) {
//		this.hsn_code = hsn_code;
//	}
//	public void setBatch_no(String batch_no) {
//		this.batch_no = batch_no;
//	}
//	public void setUnit(String unit) {
//		this.unit = unit;
//	}
//	public void setMfg_date(String mfg_date) {
//		this.mfg_date = mfg_date;
//	}
//	public void setExp_date(String exp_date) {
//		this.exp_date = exp_date;
//	}
//	public void setQuantity(int quantity) {
//		this.quantity = quantity;
//	}
//	public void setFree_quantity(String free_quantity) {
//		this.free_quantity = free_quantity;
//	}
//	public void setPrice_per_unit(double price_per_unit) {
//		this.price_per_unit = price_per_unit;
//	}
//	public void setMrp(double mrp) {
//		this.mrp = mrp;
//	}
//	public void setDiscount_percentage(Double discount_percentage) {
//		this.discount_percentage = discount_percentage;
//	}
//	public void setDiscount_amount(Double discount_amount) {
//		this.discount_amount = discount_amount;
//	}
//	public void setCgst_percentage(Double cgst_percentage) {
//		this.cgst_percentage = cgst_percentage;
//	}
//	public void setCgst_amount(Double cgst_amount) {
//		this.cgst_amount = cgst_amount;
//	}
//	public void setSgst_percentage(Double sgst_percentage) {
//		this.sgst_percentage = sgst_percentage;
//	}
//	public void setSgst_amount(Double sgst_amount) {
//		this.sgst_amount = sgst_amount;
//	}
//	public void setIgst_percentage(Double igst_percentage) {
//		this.igst_percentage = igst_percentage;
//	}
//	public void setIgst_amount(Double igst_amount) {
//		this.igst_amount = igst_amount;
//	}
//
//
//}

package com.example.demo.DTO;

import java.time.LocalDate;

import com.example.demo.model.Products;
import com.fasterxml.jackson.annotation.JsonInclude;

import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SaleItemDTO {
    private Long id;
    private Products product; // Only product ID sent from frontend

    private String hsn_code;
    private String batch_no;
    private String unit;

    private LocalDate mfg_date;
    private LocalDate exp_date;

    private Integer quantity;
    private Integer free_quantity;

    private Double price_per_unit;
    private double mrp;

    private Double discount_percentage;
    private Double discount_amount;

    private Double cgst_percentage;
    private Double cgst_amount;

    private Double sgst_percentage;
    private Double sgst_amount;

    private Double igst_percentage;
    private Double igst_amount;

    // 🟡 EXTRA product details (for display only - no frontend input required)
    private String productName;
    private String manufacturer;
    private String category;
    private Boolean isTaxInclusive;
    private Double cgstPercent;
    private Double sgstPercent;
    private Double igstPercent;
    private Double discountPercent;
    private Double itemTotal;
    
    public Double getItemTotal() {
		return itemTotal;
	}
	public void setItemTotal(Double itemTotal) {
		this.itemTotal = itemTotal;
	}
	@ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "product_id")
    private Products products;

    // 🟢 Getters & Setters
	
	

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Products getProduct() { return product; }
    public void setProduct(Products product) { this.product = product; }

    public String getHsn_code() { return hsn_code; }
    public void setHsn_code(String hsn_code) { this.hsn_code = hsn_code; }

    public String getBatch_no() { return batch_no; }
    public void setBatch_no(String batch_no) { this.batch_no = batch_no; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public LocalDate getMfg_date() { return mfg_date; }
    public void setMfg_date(LocalDate localDate) { this.mfg_date = localDate; }

    public LocalDate getExp_date() { return exp_date; }
    public void setExp_date(LocalDate exp_date) { this.exp_date = exp_date; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Integer getFree_quantity() { return free_quantity; }
    public void setFree_quantity(Integer free_quantity) { this.free_quantity = free_quantity; }

    public Double getPrice_per_unit() { return price_per_unit; }
    public void setPrice_per_unit(Double price_per_unit) { this.price_per_unit = price_per_unit; }

    public double getMrp() { return mrp; }
    public void setMrp(double mrp) { this.mrp = mrp; }

    public Double getDiscount_percentage() { return discount_percentage; }
    public void setDiscount_percentage(Double discount_percentage) { this.discount_percentage = discount_percentage; }

    public Double getDiscount_amount() { return discount_amount; }
    public void setDiscount_amount(Double discount_amount) { this.discount_amount = discount_amount; }

    public Double getCgst_percentage() { return cgst_percentage; }
    public void setCgst_percentage(Double cgst_percentage) { this.cgst_percentage = cgst_percentage; }

    public Double getCgst_amount() { return cgst_amount; }
    public void setCgst_amount(Double cgst_amount) { this.cgst_amount = cgst_amount; }

    public Double getSgst_percentage() { return sgst_percentage; }
    public void setSgst_percentage(Double sgst_percentage) { this.sgst_percentage = sgst_percentage; }

    public Double getSgst_amount() { return sgst_amount; }
    public void setSgst_amount(Double sgst_amount) { this.sgst_amount = sgst_amount; }

    
    
    public Products getProducts() {
		return products;
	}
	public void setProducts(Products products) {
		this.products = products;
	}
	public Double getIgst_percentage() { return igst_percentage; }
    public void setIgst_percentage(Double igst_percentage) { this.igst_percentage = igst_percentage; }

    public Double getIgst_amount() { return igst_amount; }
    public void setIgst_amount(Double igst_amount) { this.igst_amount = igst_amount; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public Boolean getIsTaxInclusive() { return isTaxInclusive; }
    public void setIsTaxInclusive(Boolean isTaxInclusive) { this.isTaxInclusive = isTaxInclusive; }

    public Double getCgstPercent() { return cgstPercent; }
    public void setCgstPercent(Double cgstPercent) { this.cgstPercent = cgstPercent; }

    public Double getSgstPercent() { return sgstPercent; }
    public void setSgstPercent(Double sgstPercent) { this.sgstPercent = sgstPercent; }

    public Double getIgstPercent() { return igstPercent; }
    public void setIgstPercent(Double igstPercent) { this.igstPercent = igstPercent; }

    public Double getDiscountPercent() { return discountPercent; }
    public void setDiscountPercent(Double discountPercent) { this.discountPercent = discountPercent; }
}

