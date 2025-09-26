package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "PRODUCTS2")
public class Products {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;               // frontend: product
    private String category;
    private String manufacturer;
    private String hsnCode;
    private String unit;

    private Double pricePerUnit;       // renamed from price
    private Double mrp;
    private Double purchasePrice;

    private Boolean isTaxInclusive;

    private Double gstPercentage;      // combined GST (optional, frontend has it)
    private Double cgstPercent;
    private Double sgstPercent;
    private Double igstPercent;

    private Double discountPercent;
    private Double discountAmount;

    private String batchNo;
    private LocalDate mfgDate;
    private LocalDate expDate;
    private Integer freeQuantity;
    
    //Inventory..................
    
    private Integer quantity_available;
    
    
    
    private LocalDate expired;
    private LocalDate expiring1;
    private LocalDate expiring2;




    // ----------------- Getters & Setters --------------------

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    
    

    public LocalDate getExpired() {
		return expired;
	}

	public LocalDate getExpiring1() {
		return expiring1;
	}

	public LocalDate getExpiring2() {
		return expiring2;
	}

	public void setExpired(LocalDate expired) {
		this.expired = expired;
	}

	public void setExpiring1(LocalDate expiring1) {
		this.expiring1 = expiring1;
	}

	public void setExpiring2(LocalDate expiring2) {
		this.expiring2 = expiring2;
	}

	public Integer getQuantity_available() {
		return quantity_available;
	}

	public void setQuantity_available(Integer quantity_available) {
		this.quantity_available = quantity_available;
	}

	public void setName(String name) {
        this.name = name;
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

    public String getHsnCode() {
        return hsnCode;
    }

    public void setHsnCode(String hsnCode) {
        this.hsnCode = hsnCode;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public Double getPricePerUnit() {
        return pricePerUnit;
    }

    public void setPricePerUnit(Double pricePerUnit) {
        this.pricePerUnit = pricePerUnit;
    }

    public Double getMrp() {
        return mrp;
    }

    public void setMrp(Double mrp) {
        this.mrp = mrp;
    }

    public Double getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(Double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public Boolean getIsTaxInclusive() {
        return isTaxInclusive;
    }

    public void setIsTaxInclusive(Boolean isTaxInclusive) {
        this.isTaxInclusive = isTaxInclusive;
    }

    public Double getGstPercentage() {
        return gstPercentage;
    }

    public void setGstPercentage(Double gstPercentage) {
        this.gstPercentage = gstPercentage;
    }

    public Double getCgstPercent() {
        return cgstPercent;
    }

    public void setCgstPercent(Double cgstPercent) {
        this.cgstPercent = cgstPercent;
    }

    public Double getSgstPercent() {
        return sgstPercent;
    }

    public void setSgstPercent(Double sgstPercent) {
        this.sgstPercent = sgstPercent;
    }

    public Double getIgstPercent() {
        return igstPercent;
    }

    public void setIgstPercent(Double igstPercent) {
        this.igstPercent = igstPercent;
    }

    public Double getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(Double discountPercent) {
        this.discountPercent = discountPercent;
    }

    public Double getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(Double discountAmount) {
        this.discountAmount = discountAmount;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public LocalDate getMfgDate() {
        return mfgDate;
    }

    public void setMfgDate(LocalDate mfgDate) {
        this.mfgDate = mfgDate;
    }

    public LocalDate getExpDate() {
        return expDate;
    }

    public void setExpDate(LocalDate expDate) {
        this.expDate = expDate;
    }

    public Integer getFreeQuantity() {
        return freeQuantity;
    }

    public void setFreeQuantity(Integer freeQuantity) {
        this.freeQuantity = freeQuantity;
    }
}
