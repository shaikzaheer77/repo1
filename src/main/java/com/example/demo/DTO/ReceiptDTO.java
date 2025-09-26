package com.example.demo.DTO;

import java.util.List;

import com.example.demo.model.CartItem;
import com.example.demo.model.Receipt;

public class ReceiptDTO {
	private Long id;
	private String customername;
    private long mobileno;
    private List<CartItemDTO> shopItems;
	public String getCustomername() {
		return customername;
	}
	public long getMobileno() {
		return mobileno;
	}
	public List<CartItemDTO> getShopItems() {
		return shopItems;
	}
	public void setCustomername(String customername) {
		this.customername = customername;
	}
	public void setMobileno(long mobileno) {
		this.mobileno = mobileno;
	}
	public void setShopItems(List<CartItemDTO> shopItems) {
		this.shopItems = shopItems;
	}
	 public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
}


    