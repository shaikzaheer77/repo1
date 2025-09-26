package com.example.demo.model;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;

@Entity
@Table(name = "Cartitem2")
public class CartItem implements Serializable{
	
	private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int quantity;
    private double  discountAmount;
    private double itemtotal;

    
    @ManyToOne
    @JoinColumn(name = "product_id")
    @JsonBackReference("product-cartitem")
    private Product product;

	@ManyToOne
    @JoinColumn(name = "receipt_id")
	@JsonBackReference("receipt-cartitem")
    private Receipt receipt;
    
        public double getDiscountAmount() {
		return discountAmount;
	}

	public void setDiscountAmount(double itemsubtotal) {
		this.discountAmount = itemsubtotal;
	}
	
    public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}


	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public double getItemtotal() {
		return itemtotal;
	}

	public void setItemtotal(double itemtotal) {
		this.itemtotal = itemtotal;
	}

    public Receipt getReceipt() {
        return receipt;
    }

    public void setReceipt(Receipt receipt) {
        this.receipt = receipt;
    }

}

