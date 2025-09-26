
package com.example.demo.DTO;

import java.util.List;

public class ReceiptResponseDTO {
	
	
	private Long id;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	private String name = "Walmart";
    private String address = "Nandyal Checkpost - Kurnool.";
    private long contactdetails = 659847690;
    private String website = "www.walmart.com";
	private String customername;
    private long mobileno;
    private double subTotal;
    private List<CartItemResponseDTO> shopItems;
    public String getName() {
		return name;
	}
	public String getAddress() {
		return address;
	}
	public long getContactdetails() {
		return contactdetails;
	}
	public String getWebsite() {
		return website;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public void setContactdetails(long contactdetails) {
		this.contactdetails = contactdetails;
	}
	public void setWebsite(String website) {
		this.website = website;
	}

	public String getCustomername() {
		return customername;
	}
	public long getMobileno() {
		return mobileno;
	}
	public double getSubTotal() {
		return subTotal;
	}
	public List<CartItemResponseDTO> getShopItems() {
		return shopItems;
	}
	public void setCustomername(String customername) {
		this.customername = customername;
	}
	public void setMobileno(long mobileno) {
		this.mobileno = mobileno;
	}
	public void setSubTotal(double subTotal) {
		this.subTotal = subTotal;
	}
	public void setShopItems(List<CartItemResponseDTO> shopItems) {
		this.shopItems = shopItems;
	}
}
