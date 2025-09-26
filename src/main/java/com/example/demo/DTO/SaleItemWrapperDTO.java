package com.example.demo.DTO;


import java.util.List;

public class SaleItemWrapperDTO {
    private List<SaleItemCreateDTO> items;

    public List<SaleItemCreateDTO> getItems() {
        return items;
    }

    public void setItems(List<SaleItemCreateDTO> items) {
        this.items = items;
    }
}
