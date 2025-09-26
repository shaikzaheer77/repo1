package com.example.demo.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class PurchaseItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public enum UnitChoices {
        STRIP, TAB, PCS
    }

    @ManyToOne
    @JoinColumn(name = "purchase_order_id")
    private PurchaseOrder purchaseOrder;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Products product;

    private int quantity;
    private int mrp;
    private BigDecimal purchase_rate;
    private int free_quantity;

    @Enumerated(EnumType.STRING)
    private UnitChoices unit;

    private String hsn_code;
    private String batch_no;
    

    private BigDecimal cgst_percentage;
    private BigDecimal sgst_percentage;
    private BigDecimal igst_percentage;
    
    private BigDecimal cgstAmount;
    private BigDecimal sgstAmount;
    private BigDecimal igstAmount;


    private LocalDate mfg_date;
    private LocalDate exp_date;

    private BigDecimal discount_percentage;
    private BigDecimal discount_amount;
    
    private BigDecimal itemtotal;
    
    
    
	public BigDecimal getItemtotal() {
		return itemtotal;
	}
	public void setItemtotal(BigDecimal itemtotal) {
		this.itemtotal = itemtotal;
	}
	public Long getId() {
		return id;
	}
	public PurchaseOrder getPurchaseOrder() {
		return purchaseOrder;
	}
	public Products getProduct() {
		return product;
	}
	public int getQuantity() {
		return quantity;
	}
	public int getMrp() {
		return mrp;
	}
	public BigDecimal getPurchaseRate() {
		return purchase_rate;
	}
	public int getFreeQuantity() {
		return free_quantity;
	}
	public UnitChoices getUnit() {
		return unit;
	}
	
	
	

	public String getHsnCode() {
		return hsn_code;
	}
	public String getBatchNo() {
		return batch_no;
	}
	public BigDecimal getCgstPercentage() {
		return cgst_percentage;
	}
	public BigDecimal getSgstPercentage() {
		return sgst_percentage;
	}
	public BigDecimal getIgstPercentage() {
		return igst_percentage;
	}
	public LocalDate getMfgDate() {
		return mfg_date;
	}
	public LocalDate getExpDate() {
		return exp_date;
	}
	
	
	
	
	public BigDecimal getCgstAmount() {
		return cgstAmount;
	}
	public BigDecimal getSgstAmount() {
		return sgstAmount;
	}
	public BigDecimal getIgstAmount() {
		return igstAmount;
	}
	public void setCgstAmount(BigDecimal cgstAmount) {
		this.cgstAmount = cgstAmount;
	}
	public void setSgstAmount(BigDecimal sgstAmount) {
		this.sgstAmount = sgstAmount;
	}
	public void setIgstAmount(BigDecimal igstAmount) {
		this.igstAmount = igstAmount;
	}
	public BigDecimal getDiscountPercentage() {
		return discount_percentage;
	}
	public BigDecimal getDiscountAmount() {
		return discount_amount;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public void setPurchaseOrder(PurchaseOrder purchaseOrder) {
		this.purchaseOrder = purchaseOrder;
	}
	public void setProduct(Products product) {
		this.product = product;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public void setMrp(int mrp) {
		this.mrp = mrp;
	}
	public void setPurchaseRate(BigDecimal purchaseRate) {
		this.purchase_rate = purchaseRate;
	}
	public void setFreeQuantity(int freeQuantity) {
		this.free_quantity = freeQuantity;
	}
	public void setUnit(UnitChoices unit) {
		this.unit = unit;
	}
	public void setHsnCode(String hsnCode) {
		this.hsn_code = hsnCode;
	}
	public void setBatchNo(String batchNo) {
		this.batch_no = batchNo;
	}
	public void setCgstPercentage(BigDecimal cgstPercentage) {
		this.cgst_percentage = cgstPercentage;
	}
	public void setSgstPercentage(BigDecimal sgstPercentage) {
		this.sgst_percentage = sgstPercentage;
	}
	public void setIgstPercentage(BigDecimal igstPercentage) {
		this.igst_percentage = igstPercentage;
	}
	public void setMfgDate(LocalDate mfgDate) {
		this.mfg_date = mfgDate;
	}
	public void setExpDate(LocalDate expDate) {
		this.exp_date = expDate;
	}
	public void setDiscountPercentage(BigDecimal discountPercentage) {
		this.discount_percentage = discountPercentage;
	}
	public void setDiscountAmount(BigDecimal discountAmount) {
		this.discount_amount = discountAmount;
	}
	public BigDecimal getPurchase_rate() {
		return purchase_rate;
	}
	public int getFree_quantity() {
		return free_quantity;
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
	public void setPurchase_rate(BigDecimal purchase_rate) {
		this.purchase_rate = purchase_rate;
	}
	public void setFree_quantity(int free_quantity) {
		this.free_quantity = free_quantity;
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

  
    
}
