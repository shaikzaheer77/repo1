//package com.example.demo.DTO;
//
//import com.fasterxml.jackson.annotation.JsonAlias;
//import com.fasterxml.jackson.annotation.JsonIgnore;
//
//import jakarta.validation.constraints.Min;
//import jakarta.validation.constraints.NotNull;
//
//public class SalesItemRequestDTO {
//    private Long saleId;
//
//    // Accept both "product" and "productId" from frontend
//    @JsonAlias({"product", "productId"})
//    @NotNull(message = "Product ID is required")
//    private Long productId;
//
//    @NotNull(message = "Quantity is required")
//    @Min(value = 1, message = "Quantity must be at least 1")
//    private Integer quantity;
//
//    private Double mrp;
//    private Double discountPercent;
//    private Double discountAmount;
//    private Double cgstPercent;
//    private Double sgstPercent;
//    private Double igstPercent;
//    private String manufacturingDate;
//    private String expiryDate;
//    private String batchNumber;
//    private Integer freeQuantity;
//    private String product;
//
//    // Helper method to ensure product ID is always available
//    @JsonIgnore
//    public Long resolveProductId() {
//        if (this.productId == null) {
//            throw new IllegalArgumentException("Product ID must be provided");
//        }
//        return this.productId;
//    }
//
//    // --- Getters and Setters ---
//
//    public Long getSaleId() {
//        return saleId;
//    }
//
//    public void setSaleId(Long saleId) {
//        this.saleId = saleId;
//    }
//
//    public Long getProductId() {
//        return productId;
//    }
//
//    public void setProductId(Long productId) {
//        this.productId = productId;
//    }
//
//    // Alternative setter for string product ID
//    public void setProduct(String product) {
//        if (product != null && !product.isEmpty()) {
//            try {
//                this.productId = Long.parseLong(product);
//            } catch (NumberFormatException e) {
//                throw new IllegalArgumentException("Product ID must be a valid number");
//            }
//        }
//    }
//
//    public Integer getQuantity() {
//        return quantity;
//    }
//
//    public void setQuantity(Integer quantity) {
//        this.quantity = quantity;
//    }
//    
//    
//
//    public String getProduct() {
//		return product;
//	}
//
//	public Double getMrp() {
//        return mrp;
//    }
//
//    public void setMrp(Double mrp) {
//        this.mrp = mrp;
//    }
//
//    public Double getDiscountPercent() {
//        return discountPercent;
//    }
//
//    public void setDiscountPercent(Double discountPercent) {
//        this.discountPercent = discountPercent;
//    }
//
//    public Double getDiscountAmount() {
//        return discountAmount;
//    }
//
//    public void setDiscountAmount(Double discountAmount) {
//        this.discountAmount = discountAmount;
//    }
//
//    public Double getCgstPercent() {
//        return cgstPercent;
//    }
//
//    public void setCgstPercent(Double cgstPercent) {
//        this.cgstPercent = cgstPercent;
//    }
//
//    public Double getSgstPercent() {
//        return sgstPercent;
//    }
//
//    public void setSgstPercent(Double sgstPercent) {
//        this.sgstPercent = sgstPercent;
//    }
//
//    public Double getIgstPercent() {
//        return igstPercent;
//    }
//
//    public void setIgstPercent(Double igstPercent) {
//        this.igstPercent = igstPercent;
//    }
//
//    public String getManufacturingDate() {
//        return manufacturingDate;
//    }
//
//    public void setManufacturingDate(String manufacturingDate) {
//        this.manufacturingDate = manufacturingDate;
//    }
//
//    public String getExpiryDate() {
//        return expiryDate;
//    }
//
//    public void setExpiryDate(String expiryDate) {
//        this.expiryDate = expiryDate;
//    }
//
//    public String getBatchNumber() {
//        return batchNumber;
//    }
//
//    public void setBatchNumber(String batchNumber) {
//        this.batchNumber = batchNumber;
//    }
//
//    public Integer getFreeQuantity() {
//        return freeQuantity;
//    }
//
//    public void setFreeQuantity(Integer freeQuantity) {
//        this.freeQuantity = freeQuantity;
//    }
//    
//    
//
//    @Override
//    public String toString() {
//        return "SalesItemRequestDTO{" +
//                "saleId=" + saleId +
//                ", productId=" + productId +
//                ", quantity=" + quantity +
//                ", mrp=" + mrp +
//                '}';
//    }
//}
package com.example.demo.DTO;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class SalesItemRequestDTO {

    private Long saleId;

    // Accept "product" or "productId" from frontend as a string
    @JsonAlias({"product", "productId"})
    private String productIdStr;

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;

    private Double mrp;
    private Double discountPercent;
    private Double discountAmount;
    private Double cgstPercent;
    private Double sgstPercent;
    private Double igstPercent;
    private String manufacturingDate;
    private String expiryDate;
    private String batchNumber;
    private Integer freeQuantity;

    private String product; // optional, for display/reference

    // ✅ Safely resolve productId from the received string
    @JsonIgnore
    public Long resolveProductId() {
        if (productIdStr == null || productIdStr.isBlank()) {
            throw new IllegalArgumentException("❌ Product ID must be provided");
        }
        try {
            return Long.parseLong(productIdStr);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("❌ Invalid Product ID format: " + productIdStr);
        }
    }

    // --- Getters and Setters ---

    public Long getSaleId() {
        return saleId;
    }

    public void setSaleId(Long saleId) {
        this.saleId = saleId;
    }

    public String getProductIdStr() {
        return productIdStr;
    }

    public void setProductIdStr(String productIdStr) {
        this.productIdStr = productIdStr;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getMrp() {
        return mrp;
    }

    public void setMrp(Double mrp) {
        this.mrp = mrp;
    }

    public Double getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(Double discountPercent) {
        this.discountPercent = discountPercent;
    }

    public Double getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(Double discountAmount) {
        this.discountAmount = discountAmount;
    }

    public Double getCgstPercent() {
        return cgstPercent;
    }

    public void setCgstPercent(Double cgstPercent) {
        this.cgstPercent = cgstPercent;
    }

    public Double getSgstPercent() {
        return sgstPercent;
    }

    public void setSgstPercent(Double sgstPercent) {
        this.sgstPercent = sgstPercent;
    }

    public Double getIgstPercent() {
        return igstPercent;
    }

    public void setIgstPercent(Double igstPercent) {
        this.igstPercent = igstPercent;
    }

    public String getManufacturingDate() {
        return manufacturingDate;
    }

    public void setManufacturingDate(String manufacturingDate) {
        this.manufacturingDate = manufacturingDate;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getBatchNumber() {
        return batchNumber;
    }

    public void setBatchNumber(String batchNumber) {
        this.batchNumber = batchNumber;
    }

    public Integer getFreeQuantity() {
        return freeQuantity;
    }

    public void setFreeQuantity(Integer freeQuantity) {
        this.freeQuantity = freeQuantity;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    @Override
    public String toString() {
        return "SalesItemRequestDTO{" +
                "saleId=" + saleId +
                ", productIdStr='" + productIdStr + '\'' +
                ", quantity=" + quantity +
                ", mrp=" + mrp +
                '}';
    }
}

