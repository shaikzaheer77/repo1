package com.example.demo.DTO;

import java.util.List;

public class SalesItemListRequestDTO {
	
	    private String productName; // ✅ Required
	    private Long productId;     // ✅ Optional
	    private Integer quantity;
	    private Double mrp;
	    private Double discountPercent;
	    private Double cgstPercent;
	    private Double sgstPercent;
	    private Double igst_percentage;
		public String getProductName() {
			return productName;
		}
		public Long getProductId() {
			return productId;
		}
		public Integer getQuantity() {
			return quantity;
		}
		public Double getMrp() {
			return mrp;
		}
		public Double getDiscountPercent() {
			return discountPercent;
		}
		public Double getCgstPercent() {
			return cgstPercent;
		}
		public Double getSgstPercent() {
			return sgstPercent;
		}
		public Double getIgst_percentage() {
			return igst_percentage;
		}
		public void setProductName(String productName) {
			this.productName = productName;
		}
		public void setProductId(Long productId) {
			this.productId = productId;
		}
		public void setQuantity(Integer quantity) {
			this.quantity = quantity;
		}
		public void setMrp(Double mrp) {
			this.mrp = mrp;
		}
		public void setDiscountPercent(Double discountPercent) {
			this.discountPercent = discountPercent;
		}
		public void setCgstPercent(Double cgstPercent) {
			this.cgstPercent = cgstPercent;
		}
		public void setSgstPercent(Double sgstPercent) {
			this.sgstPercent = sgstPercent;
		}
		public void setIgst_percentage(Double igst_percentage) {
			this.igst_percentage = igst_percentage;
		}
	    
	    // other fields...

    private List<SalesItemRequestDTO> items;

    public List<SalesItemRequestDTO> getItems() {
        return items;
    }

    public void setItems(List<SalesItemRequestDTO> items) {
        this.items = items;
    }
    
    
}