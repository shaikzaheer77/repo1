package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "product1")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String productname;
    private int productprice;
    private double discount;
    

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("product-cartitem")
    private List<CartItem> cartitem = new ArrayList<>();
    
    
    public Product() {
    }
    public Product(Long id) {
        this.id = id;
    }
    public List<CartItem> getCartItem() {
        return cartitem;
    }

    public void setCartItem(List<CartItem> cartitem) {
        this.cartitem = cartitem;
    }
    
	public Long getId() {
		return id;
	}
	public String getProductname() {
		return productname;
	}
	public int getProductprice() {
		return productprice;
	}
	public double getDiscount() {
		return discount;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public void setProductname(String productname) {
		this.productname = productname;
	}
	public void setProductprice(int productprice) {
		this.productprice = productprice;
	}
	public void setDiscount(double discount) {
		this.discount = discount;
	}
	
}
