package com.example.demo.DTO;

import java.util.List;

import com.example.demo.model.Sale;

import jakarta.persistence.Column;

public class SaleCreateDTO {
	
private Long id;
    

    private Long customer;
    private Long doctor;

    private String date;
    private String payment_mode;
    private String payment_date;

    private Double freight_charges;
    private Double bill_discount;
    private Double round_off;
    private Double total_paid;
    private Double balance;

    private Double subTotal;
    private Double totalGst;
    private Double grandTotal;
    
    @Column(unique = true)
    private String invoiceNumber;

    private List<SaleItemCreateDTO> items;
    
    
    public SaleCreateDTO() {}
    public SaleCreateDTO(Sale sale) {
        this.id = sale.getId();
        this.invoiceNumber = sale.getInvoiceNumber();
        this.date = sale.getDate() != null ? sale.getDate().toString() : null;
        this.payment_date = sale.getPayment_date() != null ? sale.getPayment_date().toString() : null;
        this.payment_mode = sale.getPayment_mode();
        this.freight_charges = sale.getFreight_charges();
        this.bill_discount = sale.getBill_discount();
        this.round_off = sale.getRound_off();
        this.total_paid = sale.getTotal_paid();
        this.balance = sale.getBalance();
        this.subTotal = sale.getSubTotal();
        this.totalGst = sale.getTotalGst();
        this.grandTotal = sale.getGrandTotal();

        if (sale.getCustomer() != null) {
            this.customer = sale.getCustomer().getId();
        }

        if (sale.getDoctor() != null) {
            this.doctor= sale.getDoctor().getId();
        }

        // Map SaleItem list to SaleItemDTOs (if available)
        if (sale.getItems() != null) {
            this.items = sale.getItems().stream()
                .map(item -> {
                	SaleItemCreateDTO dto = new SaleItemCreateDTO();
                    dto.setId(item.getId());
                    dto.setProduct(item.getProduct().getId());
                    dto.setBatch_no(item.getBatch_no());
                    dto.setHsn_code(item.getHsn_code());
                    dto.setUnit(item.getUnit());
                    dto.setMfg_date(item.getMfg_date());
                    dto.setExp_date(item.getExp_date());
                    dto.setQuantity(item.getQuantity());
                    dto.setFree_quantity(item.getFree_quantity());
                    dto.setPrice_per_unit(item.getPrice_per_unit());
                    dto.setMrp(item.getMrp());
                    dto.setDiscount_percentage(item.getDiscount_percentage());
                    dto.setDiscount_amount(item.getDiscount_amount());
                    dto.setCgst_percentage(item.getCgst_percentage());
                    dto.setCgst_amount(item.getCgst_amount());
                    dto.setSgst_percentage(item.getSgst_percentage());
                    dto.setSgst_amount(item.getSgst_amount());
                    dto.setIgst_percentage(item.getIgst_percentage());
                    dto.setIgst_amount(item.getIgst_amount());
                    return dto;
                })
                .toList();
        }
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

	public String getDate() {
		return date;
	}

	public String getPayment_mode() {
		return payment_mode;
	}

	public String getPayment_date() {
		return payment_date;
	}

	public Double getFreight_charges() {
		return freight_charges;
	}

	public Double getBill_discount() {
		return bill_discount;
	}

	public Double getRound_off() {
		return round_off;
	}

	public Double getTotal_paid() {
		return total_paid;
	}

	public Double getBalance() {
		return balance;
	}

	public Double getSubTotal() {
		return subTotal;
	}

	public Double getTotalGst() {
		return totalGst;
	}

	public Double getGrandTotal() {
		return grandTotal;
	}

	public List<SaleItemCreateDTO> getItems() {
		return items;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setCustomerId(Long customerId) {
		this.customer = customerId;
	}

	public void setDoctorId(Long doctorId) {
		this.doctor = doctorId;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public void setPayment_mode(String payment_mode) {
		this.payment_mode = payment_mode;
	}

	public void setPayment_date(String payment_date) {
		this.payment_date = payment_date;
	}

	public void setFreight_charges(Double freight_charges) {
		this.freight_charges = freight_charges;
	}

	public void setBill_discount(Double bill_discount) {
		this.bill_discount = bill_discount;
	}

	public void setRound_off(Double round_off) {
		this.round_off = round_off;
	}

	public void setTotal_paid(Double total_paid) {
		this.total_paid = total_paid;
	}

	public void setBalance(Double balance) {
		this.balance = balance;
	}

	public void setSubTotal(Double subTotal) {
		this.subTotal = subTotal;
	}

	public void setTotalGst(Double totalGst) {
		this.totalGst = totalGst;
	}

	public void setGrandTotal(Double grandTotal) {
		this.grandTotal = grandTotal;
	}

	public void setItems(List<SaleItemCreateDTO> items) {
		this.items = items;
	}

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

}
