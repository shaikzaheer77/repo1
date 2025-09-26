package com.example.demo.DTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PurchaseOrderDTO {
    private Long id;
    
    
    private String invoice_no;
    private LocalDate invoiceDate;
    private String referenceNo1;
    private String referenceNo2;
//    private String purchaseType;
//    private String taxType;
    private Long supplier; // ID
    private SupplierDTO supplierDetails; 

    private String supplierInvoiceno;
    private LocalDate supplierInvoiceDate;
    private String remarks;
    private String hnsCode;
    private BigDecimal totalAmount;
    private BigDecimal subTotal;
    private BigDecimal totalGst;
    private BigDecimal previousDue;
    private BigDecimal freight_charges;
    private BigDecimal billDiscount;
    private BigDecimal roundOff;
//    private BigDecimal totalPaid;
    private BigDecimal total_paid;
    private BigDecimal balance;
    private LocalDate createdAt;
    
    
    private List<PurchaseItemDTO> items;

    
	public String getInvoice_no() {
		return invoice_no;
	}
	public BigDecimal getFreight_charges() {
		return freight_charges;
	}
	public void setInvoice_no(String invoice_no) {
		this.invoice_no = invoice_no;
	}
	public void setFreight_charges(BigDecimal freight_charges) {
		this.freight_charges = freight_charges;
	}
	public Long getId() {
		return id;
	}
	public String getInvoiceNo() {
		return invoice_no;
	}
	public LocalDate getInvoiceDate() {
		return invoiceDate;
	}
	public String getReferenceNo1() {
		return referenceNo1;
	}
	public String getReferenceNo2() {
		return referenceNo2;
	}

	public Long getSupplier() {
		return supplier;
	}
	public String getSupplierInvoiceno() {
		return supplierInvoiceno;
	}
	public LocalDate getSupplierInvoiceDate() {
		return supplierInvoiceDate;
	}
	public String getRemarks() {
		return remarks;
	}
	public String getHnsCode() {
		return hnsCode;
	}
	
	
	
	public BigDecimal getTotal_paid() {
		return total_paid;
	}
	public void setTotal_paid(BigDecimal total_paid) {
		this.total_paid = total_paid;
	}
	public SupplierDTO getSupplierDetails() {
		return supplierDetails;
	}
	public void setSupplierDetails(SupplierDTO supplierDetails) {
		this.supplierDetails = supplierDetails;
	}
	public List<PurchaseItemDTO> getItems() {
		return items;
	}
	public void setItems(List<PurchaseItemDTO> items) {
		this.items = items;
	}
	public BigDecimal getTotalAmount() {
		return totalAmount;
	}
	public BigDecimal getSubTotal() {
		return subTotal;
	}
	public BigDecimal getTotalGst() {
		return totalGst;
	}
	public BigDecimal getPreviousDue() {
		return previousDue;
	}

	public BigDecimal getBillDiscount() {
		return billDiscount;
	}
	public BigDecimal getRoundOff() {
		return roundOff;
	}
	public BigDecimal getBalance() {
		return balance;
	}
	public LocalDate getCreatedAt() {
		return createdAt;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoice_no = invoiceNo;
	}
	public void setInvoiceDate(LocalDate invoiceDate) {
		this.invoiceDate = invoiceDate;
	}
	public void setReferenceNo1(String referenceNo1) {
		this.referenceNo1 = referenceNo1;
	}
	public void setReferenceNo2(String referenceNo2) {
		this.referenceNo2 = referenceNo2;
	}

	public void setSupplier(Long supplier) {
		this.supplier = supplier;
	}
	public void setSupplierInvoiceno(String supplierInvoiceno) {
		this.supplierInvoiceno = supplierInvoiceno;
	}
	public void setSupplierInvoiceDate(LocalDate supplierInvoiceDate) {
		this.supplierInvoiceDate = supplierInvoiceDate;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public void setHnsCode(String hnsCode) {
		this.hnsCode = hnsCode;
	}
	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}
	public void setSubTotal(BigDecimal subTotal) {
		this.subTotal = subTotal;
	}
	public void setTotalGst(BigDecimal totalGst) {
		this.totalGst = totalGst;
	}
	public void setPreviousDue(BigDecimal previousDue) {
		this.previousDue = previousDue;
	}
	public void setBillDiscount(BigDecimal billDiscount) {
		this.billDiscount = billDiscount;
	}
	public void setRoundOff(BigDecimal roundOff) {
		this.roundOff = roundOff;
	}
	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}
	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}

    
    

}
