// SaleItemListRequestDTO.java
package com.example.demo.DTO;

import java.util.List;

public class SaleItemListRequestDTO {
    private List<SalesItemRequestDTO> items;

    public List<SalesItemRequestDTO> getItems() {
        return items;
    }

    public void setItems(List<SalesItemRequestDTO> items) {
        this.items = items;
    }
}
