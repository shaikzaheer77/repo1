package com.example.demo.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class PurchaseOrder {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true)
    private String invoice_no;
    private LocalDate invoiceDate;
    private String referenceNo1;
    private String referenceNo2;

    private String supplierInvoiceno;
    private LocalDate supplierInvoiceDate;
    private String remarks;
    private String hnsCode;

    private BigDecimal totalAmount;
    private BigDecimal subTotal;
    private BigDecimal totalGst;
    private BigDecimal previousDue;
    private BigDecimal billDiscount = BigDecimal.ZERO;
    private BigDecimal roundOff = BigDecimal.ZERO;
    private BigDecimal totalPaid = BigDecimal.ZERO;
    private BigDecimal balance;
    
    private BigDecimal freight_charges = BigDecimal.ZERO;

    private LocalDate createdAt = LocalDate.now();
    
    
    @ManyToOne
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;
    
    public enum PurchaseType {
        CASH, CREDIT
    }

    public enum TaxType {
        INCLUSIVE, EXCLUSIVE
    }

    @Enumerated(EnumType.STRING)
    private PurchaseType purchaseType = PurchaseType.CREDIT;

    @Enumerated(EnumType.STRING)
    private TaxType taxType;
    
	public Long getId() {
		return id;
	}


	
	public BigDecimal getFreight_charges() {
		return freight_charges;
	}



	public void setFreight_charges(BigDecimal freight_charges) {
		this.freight_charges = freight_charges;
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

	public PurchaseType getPurchaseType() {
		return purchaseType;
	}

	public TaxType getTaxType() {
		return taxType;
	}

	public Supplier getSupplier() {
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

	public BigDecimal getTotalPaid() {
		return totalPaid;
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


	public String getInvoice_no() {
		return invoice_no;
	}


	public void setInvoice_no(String invoice_no) {
		this.invoice_no = invoice_no;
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

	public void setPurchaseType(PurchaseType purchaseType) {
		this.purchaseType = purchaseType;
	}

	public void setTaxType(TaxType taxType) {
		this.taxType = taxType;
	}

	public void setSupplier(Supplier supplier) {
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

	public void setTotalPaid(BigDecimal totalPaid) {
		this.totalPaid = totalPaid;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	public void setCreatedAt(LocalDate createdAt) {
		this.createdAt = createdAt;
	}


    
}
