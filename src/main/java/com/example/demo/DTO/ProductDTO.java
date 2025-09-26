package com.example.demo.DTO;

import java.time.LocalDate;

import com.example.demo.model.Products;

public class ProductDTO {

    private Long id;                    // maps to product ID
    private String product;            // name of the product
    private String category;
    private String manufacturer;
    private String hsn_code;
    private String unit;

    private Double price_per_unit;
    private Double mrp;
    private Double purchase_price;

    private Boolean isTaxInclusive;

    private Double gst_percentage;
    private Double cgst_percentage;
    private Double sgst_percentage;
    private Double igst_percentage;

    private Double discount_percentage;
    private Double discount_amount;

    private String batch_no;
    private LocalDate mfg_date;
    private LocalDate exp_date;

    private Integer free_quantity;
    private Integer quantity_available;

    public ProductDTO() {}

    public ProductDTO(Products p) {
        this.id = p.getId();                         // product ID
        this.product = p.getName();                  // ✅ name used in search dropdown
        this.category = p.getCategory();
        this.manufacturer = p.getManufacturer();
        this.hsn_code = p.getHsnCode();
        this.unit = p.getUnit();

        this.price_per_unit = p.getPricePerUnit();
        this.mrp = p.getMrp();
        this.purchase_price = p.getPurchasePrice();

        this.isTaxInclusive = p.getIsTaxInclusive();

        this.gst_percentage = p.getGstPercentage();
        this.cgst_percentage = p.getCgstPercent();
        this.sgst_percentage = p.getSgstPercent();
        this.igst_percentage = p.getIgstPercent();

        this.discount_percentage = p.getDiscountPercent();
        this.discount_amount = p.getDiscountAmount();
        
        this.quantity_available = p.getQuantity_available();

        this.batch_no = p.getBatchNo();
        this.mfg_date = p.getMfgDate();
        this.exp_date = p.getExpDate();
        this.free_quantity = p.getFreeQuantity();
    }
    
 // In ProductDTO.java
    @Override
    public String toString() {
        return "ProductDTO{" +
                "id=" + id +
                ", product='" + product + '\'' +
                ", hsn_code='" + hsn_code + '\'' +
                ", manufacturer='" + manufacturer + '\'' +
                // Add other important fields you want to check
                '}';
    }


    public Long getId() {
        return id;
    }
    
    

    public Integer getQuantity_available() {
		return quantity_available;
	}

	public void setQuantity_available(Integer quantity_available) {
		this.quantity_available = quantity_available;
	}

	public void setId(Long id) {
        this.id = id;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getHsn_code() {
        return hsn_code;
    }

    public void setHsn_code(String hsn_code) {
        this.hsn_code = hsn_code;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public Double getPrice_per_unit() {
        return price_per_unit;
    }

    public void setPrice_per_unit(Double price_per_unit) {
        this.price_per_unit = price_per_unit;
    }

    public Double getMrp() {
        return mrp;
    }

    public void setMrp(Double mrp) {
        this.mrp = mrp;
    }

    public Double getPurchase_price() {
        return purchase_price;
    }

    public void setPurchase_price(Double purchase_price) {
        this.purchase_price = purchase_price;
    }

    public Boolean getIsTaxInclusive() {
        return isTaxInclusive;
    }

    public void setIsTaxInclusive(Boolean isTaxInclusive) {
        this.isTaxInclusive = isTaxInclusive;
    }

    public Double getGst_percentage() {
        return gst_percentage;
    }

    public void setGst_percentage(Double gst_percentage) {
        this.gst_percentage = gst_percentage;
    }

    public Double getCgst_percentage() {
        return cgst_percentage;
    }

    public void setCgst_percentage(Double cgst_percentage) {
        this.cgst_percentage = cgst_percentage;
    }

    public Double getSgst_percentage() {
        return sgst_percentage;
    }

    public void setSgst_percentage(Double sgst_percentage) {
        this.sgst_percentage = sgst_percentage;
    }

    public Double getIgst_percentage() {
        return igst_percentage;
    }

    public void setIgst_percentage(Double igst_percentage) {
        this.igst_percentage = igst_percentage;
    }

    public Double getDiscount_percentage() {
        return discount_percentage;
    }

    public void setDiscount_percentage(Double discount_percentage) {
        this.discount_percentage = discount_percentage;
    }

    public Double getDiscount_amount() {
        return discount_amount;
    }

    public void setDiscount_amount(Double discount_amount) {
        this.discount_amount = discount_amount;
    }

    public String getBatch_no() {
        return batch_no;
    }

    public void setBatch_no(String batch_no) {
        this.batch_no = batch_no;
    }

    public LocalDate getMfg_date() {
        return mfg_date;
    }

    public void setMfg_date(LocalDate mfg_date) {
        this.mfg_date = mfg_date;
    }

    public LocalDate getExp_date() {
        return exp_date;
    }

    public void setExp_date(LocalDate exp_date) {
        this.exp_date = exp_date;
    }

    public Integer getFree_quantity() {
        return free_quantity;
    }

    public void setFree_quantity(Integer free_quantity) {
        this.free_quantity = free_quantity;
    }
}
