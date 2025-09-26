//package com.example.demo.DTO;
//
//public class SaleResponseDTO {
//
//    private SaleDTO sale;
//    private CustomerDTO customer;
//
//    public SaleResponseDTO() {}
//
//    public SaleResponseDTO(SaleDTO sale, CustomerDTO customer) {
//        this.sale = sale;
//        this.customer = customer;
//    }
//
//    public SaleDTO getSale() {
//        return sale;
//    }
//
//    public void setSale(SaleDTO sale) {
//        this.sale = sale;
//    }
//
//    public CustomerDTO getCustomer() {
//        return customer;
//    }
//
//    public void setCustomer(CustomerDTO customer) {
//        this.customer = customer;
//    }
//}
package com.example.demo.DTO;

public class SaleResponseDTO {

    private SaleDTO sale;
    private CustomerDTO customer;

    public SaleResponseDTO() {}

    public SaleResponseDTO(SaleDTO sale, CustomerDTO customer) {
        this.sale = sale;
        this.customer = customer;
    }

    public SaleDTO getSale() {
        return sale;
    }

    public void setSale(SaleDTO sale) {
        this.sale = sale;
    }

    public CustomerDTO getCustomer() {
        return customer;
    }

    public void setCustomer(CustomerDTO customer) {
        this.customer = customer;
    }

    // ✅ This exposes sale.id as a top-level field in JSON
    public Long getId() {
        return sale != null ? sale.getId() : null;
    }
}

