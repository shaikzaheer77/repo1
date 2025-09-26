package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "receipt1S")
public class Receipt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;
	private String name = "Walmart";
    private String address = "Nandyal Checkpost - Kurnool.";
    private long contactdetails = 659847690;
    private String website = "www.walmart.com";
    private String customername;
    private long mobileno;
    private double subTotal;
   
    @OneToMany(mappedBy = "receipt", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("receipt-cartitem")
    private List<CartItem> shopItems = new ArrayList<>();
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public long getContactdetails() {
		return contactdetails;
	}
	public void setContactdetails(long contactdetails) {
		this.contactdetails = contactdetails;
	}
	public String getWebsite() {
		return website;
	}
	public void setWebsite(String website) {
		this.website = website;
	}
	public String getCustomername() {
		return customername;
	}
	public void setCustomername(String customername) {
		this.customername = customername;
	}
	public long getMobileno() {
		return mobileno;
	}
	public void setMobileno(long mobileno) {
		this.mobileno = mobileno;
	}

    public List<CartItem> getShopItems() {
        return shopItems;
    }

    public void setShopItems(List<CartItem> shopItems) {
        this.shopItems = shopItems;
    }
	
	public double getSubTotal() {
			return subTotal;
		}

		public void setSubTotal(double subTotal) {
			this.subTotal = subTotal;
		}
}
       
       
      