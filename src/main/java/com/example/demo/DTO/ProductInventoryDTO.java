//package com.example.demo.DTO;
//
//import com.example.demo.model.Inventory;
//import com.example.demo.model.Products;
//
//public class ProductInventoryDTO {
//	  private Long productId;
//    private Long product_id;
//    private String name;
//    private String manufacturer;
//    private String hsn_code;
//    private String unit;
//    private Double mrp;
//    private Double price_per_unit;
//
//    private Double cgst_percentage;
//    private Double sgst_percentage;
//    private Double igst_percentage;
//
//    private String batch_no;
//    private String mfg_date;
//    private String exp_date;
//
//    private Double discount_percentage;
//    private Double discount_amount;
//    private Integer quantity;
//    private Integer free_quantity;
//
//    public ProductInventoryDTO(Products p, Inventory inv) {
//        if (p != null) {
//            this.product_id = p.getId();
//            this.name = p.getName() != null ? p.getName() : "";
//            this.manufacturer = p.getManufacturer() != null ? p.getManufacturer() : "";
//            this.hsn_code = p.getHsnCode() != null ? p.getHsnCode() : "";
//            this.unit = p.getUnit() != null ? p.getUnit() : "";
//            this.mrp = p.getMrp() != null ? p.getMrp() : 0.0;
//        }
//
//        if (inv != null) {
//            this.price_per_unit = inv.getRate() != null ? inv.getRate() : 0.0;
//
//            this.cgst_percentage = inv.getCgstPercent() != null ? inv.getCgstPercent() : 0.0;
//            this.sgst_percentage = inv.getSgstPercent() != null ? inv.getSgstPercent() : 0.0;
//            this.igst_percentage = inv.getIgstPercent() != null ? inv.getIgstPercent() : 0.0;
//
//            this.batch_no = inv.getBatchNumber() != null ? inv.getBatchNumber() : "";
//            this.mfg_date = inv.getMfgDate() != null ? inv.getMfgDate().toString() : "";
//            this.exp_date = inv.getExpDate() != null ? inv.getExpDate().toString() : "";
//
//            this.discount_percentage = inv.getDiscountPercent() != null ? inv.getDiscountPercent() : 0.0;
//            this.discount_amount = inv.getDiscountAmount() != null ? inv.getDiscountAmount() : 0.0;
//
//            this.quantity = inv.getQuantity() != null ? inv.getQuantity() : 0;
//            this.free_quantity = inv.getFreeQuantity() != null ? inv.getFreeQuantity() : 0;
//        } else {
//            // default fallback values if inventory is null
//            this.price_per_unit = 0.0;
//            this.cgst_percentage = 0.0;
//            this.sgst_percentage = 0.0;
//            this.igst_percentage = 0.0;
//            this.batch_no = "";
//            this.mfg_date = "";
//            this.exp_date = "";
//            this.discount_percentage = 0.0;
//            this.discount_amount = 0.0;
//            this.quantity = 0;
//            this.free_quantity = 0;
//        }
//    }
//
//    // ✅ Getters and Setters using snake_case (matching frontend exactly)
//
//    public Long getProduct_id() {
//        return product_id;
//    }
//
//    public void setProduct_id(Long product_id) {
//        this.product_id = product_id;
//    }
//
//    public String getName() {
//        return name;
//    }
//    public void setName(String name) {
//        this.name = name;
//    }
//
//
//    public String getManufacturer() {
//        return manufacturer;
//    }
//
//    public void setManufacturer(String manufacturer) {
//        this.manufacturer = manufacturer;
//    }
//
//    public String getHsn_code() {
//        return hsn_code;
//    }
//
//    public void setHsn_code(String hsn_code) {
//        this.hsn_code = hsn_code;
//    }
//
//    public String getUnit() {
//        return unit;
//    }
//
//    public void setUnit(String unit) {
//        this.unit = unit;
//    }
//
//    public Double getMrp() {
//        return mrp;
//    }
//
//    public void setMrp(Double mrp) {
//        this.mrp = mrp;
//    }
//
//    public Double getPrice_per_unit() {
//        return price_per_unit;
//    }
//
//    public void setPrice_per_unit(Double price_per_unit) {
//        this.price_per_unit = price_per_unit;
//    }
//
//    public Double getCgst_percentage() {
//        return cgst_percentage;
//    }
//
//    public void setCgst_percentage(Double cgst_percentage) {
//        this.cgst_percentage = cgst_percentage;
//    }
//
//    public Double getSgst_percentage() {
//        return sgst_percentage;
//    }
//
//    public void setSgst_percentage(Double sgst_percentage) {
//        this.sgst_percentage = sgst_percentage;
//    }
//
//    public Double getIgst_percentage() {
//        return igst_percentage;
//    }
//
//    public void setIgst_percentage(Double igst_percentage) {
//        this.igst_percentage = igst_percentage;
//    }
//
//    public String getBatch_no() {
//        return batch_no;
//    }
//
//    public void setBatch_no(String batch_no) {
//        this.batch_no = batch_no;
//    }
//
//    public String getMfg_date() {
//        return mfg_date;
//    }
//
//    public void setMfg_date(String mfg_date) {
//        this.mfg_date = mfg_date;
//    }
//
//    public String getExp_date() {
//        return exp_date;
//    }
//
//    public void setExp_date(String exp_date) {
//        this.exp_date = exp_date;
//    }
//
//    public Double getDiscount_percentage() {
//        return discount_percentage;
//    }
//
//    public void setDiscount_percentage(Double discount_percentage) {
//        this.discount_percentage = discount_percentage;
//    }
//
//    public Double getDiscount_amount() {
//        return discount_amount;
//    }
//
//    public void setDiscount_amount(Double discount_amount) {
//        this.discount_amount = discount_amount;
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
//    public Integer getFree_quantity() {
//        return free_quantity;
//    }
//
//    public void setFree_quantity(Integer free_quantity) {
//        this.free_quantity = free_quantity;
//    }
//}
