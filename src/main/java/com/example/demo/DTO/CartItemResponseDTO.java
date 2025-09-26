package com.example.demo.DTO;

public class CartItemResponseDTO {
    private int quantity;
    private double itemtotal;
    private double discountAmount;
    private Long productId;
    private String productname;
    private int productprice;
	public int getQuantity() {
		return quantity;
	}
	public double getItemtotal() {
		return itemtotal;
	}
	public double getDiscountAmount() {
		return discountAmount;
	}
	public Long getProductId() {
		return productId;
	}
	public String getProductname() {
		return productname;
	}
	public int getProductprice() {
		return productprice;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public void setItemtotal(double itemtotal) {
		this.itemtotal = itemtotal;
	}
	public void setDiscountAmount(double discountAmount) {
		this.discountAmount = discountAmount;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public void setProductname(String productname) {
		this.productname = productname;
	}
	public void setProductprice(int productprice) {
		this.productprice = productprice;
	}

   
}
