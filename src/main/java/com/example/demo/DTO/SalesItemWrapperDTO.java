package com.example.demo.DTO;

import java.util.List;

public class SalesItemWrapperDTO {
    private List<SalesItemRequestDTO> items;

    // Getters and Setters
    public List<SalesItemRequestDTO> getItems() {
        return items;
    }

    public void setItems(List<SalesItemRequestDTO> items) {
        this.items = items;
    }
}
