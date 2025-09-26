package com.example.demo.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String supplier_name;
    private String address;
    private String city;
    private String state;
    private String postal_code;
    private String contact;
    private String email;
    private String gstin;
    private String licenseno;
    private String pan;
    private BigDecimal opening_balance;
    private String credit_limit;
    private String remarks;
    private String account_name;
    private String account_no;
    private String bank;
    private String branch;
    private String ifsc_code;

    private LocalDateTime created_at = LocalDateTime.now();

	public Long getId() {
		return id;
	}

	public String getSupplier_name() {
		return supplier_name;
	}

	public String getAddress() {
		return address;
	}

	public String getCity() {
		return city;
	}

	public String getState() {
		return state;
	}

	public String getPostal_code() {
		return postal_code;
	}

	public String getContact() {
		return contact;
	}

	public String getEmail() {
		return email;
	}

	public String getGstin() {
		return gstin;
	}

	public String getLicenseno() {
		return licenseno;
	}

	public String getPan() {
		return pan;
	}

	public BigDecimal getOpening_balance() {
		return opening_balance;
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

	public String getIfsc_code() {
		return ifsc_code;
	}

	public LocalDateTime getCreated_at() {
		return created_at;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setSupplier_name(String supplier_name) {
		this.supplier_name = supplier_name;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public void setState(String state) {
		this.state = state;
	}

	public void setPostal_code(String postal_code) {
		this.postal_code = postal_code;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setGstin(String gstin) {
		this.gstin = gstin;
	}

	public void setLicenseno(String licenseno) {
		this.licenseno = licenseno;
	}

	public void setPan(String pan) {
		this.pan = pan;
	}

	public void setOpening_balance(BigDecimal opening_balance) {
		this.opening_balance = opening_balance;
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

	public void setIfsc_code(String ifsc_code) {
		this.ifsc_code = ifsc_code;
	}

	public void setCreated_at(LocalDateTime created_at) {
		this.created_at = created_at;
	}
    
    
}
