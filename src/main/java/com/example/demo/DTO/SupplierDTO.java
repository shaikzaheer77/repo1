package com.example.demo.DTO;

import java.math.BigDecimal;

public class SupplierDTO {
    private Long id;
    private String supplier_name;
    private String contact;
    private String email;
    private String state;
    private String licenseno;
    private String opening_balance;
    private String address;
    private String postal_code;
    private String gstin;
    private String pan;
    private String credit_limit;
    private String remarks;
    private String account_name;
    private String account_no;
    private String bank;
    private String branch;
    private String city;
    private String ifsc_code;
    
    // Add more fields if you want (like address, gstin, etc.)

    // Getters and Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getSupplier_name() {
        return supplier_name;
    }
    public void setSupplier_name(String supplier_name) {
        this.supplier_name = supplier_name;
    }
    
    

    public String getState() {
		return state;
	}
	public String getLicenseno() {
		return licenseno;
	}
	public String getOpening_balance() {
		return opening_balance;
	}
	public void setState(String state) {
		this.state = state;
	}
	public void setLicenseno(String licenseno) {
		this.licenseno = licenseno;
	}
	public void setOpening_balance(String opening_balance) {
		this.opening_balance = opening_balance;
	}
	public String getContact() {
        return contact;
    }
    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
	public String getAddress() {
		return address;
	}
	public String getPostal_code() {
		return postal_code;
	}
	public String getGstin() {
		return gstin;
	}
	public String getPan() {
		return pan;
	}
	public String getCredit_limit() {
		return credit_limit;
	}
	public String getRemarks() {
		return remarks;
	}
	public String getAccount_name() {
		return account_name;
	}
	public String getAccount_no() {
		return account_no;
	}
	public String getBank() {
		return bank;
	}
	public String getBranch() {
		return branch;
	}
	public String getCity() {
		return city;
	}
	public String getIfsc_code() {
		return ifsc_code;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public void setPostal_code(String postal_code) {
		this.postal_code = postal_code;
	}
	public void setGstin(String gstin) {
		this.gstin = gstin;
	}
	public void setPan(String pan) {
		this.pan = pan;
	}
	public void setCredit_limit(String credit_limit) {
		this.credit_limit = credit_limit;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public void setAccount_name(String account_name) {
		this.account_name = account_name;
	}
	public void setAccount_no(String account_no) {
		this.account_no = account_no;
	}
	public void setBank(String bank) {
		this.bank = bank;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public void setIfsc_code(String ifsc_code) {
		this.ifsc_code = ifsc_code;
	}
	public void setOpening_balance(BigDecimal opening_balance2) {
		// TODO Auto-generated method stub
		
	}
    
    
    
}
