package com.example.demo.DTO;

import com.example.demo.model.Salesman;

public class SalesmanDTO {

    private Long id;
    private String salesman;
    private String mobile;
    private String email;

    public SalesmanDTO() {}

    public SalesmanDTO(Salesman s) {
        this.id = s.getId();
        this.salesman = s.getsalesman(); // getter method from entity
        this.email = s.getEmail();
        this.mobile = s.getMobile();
    }

    public Long getId() {
        return id;
    }

    public String getSalesman() {
        return salesman;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setSalesman(String salesman) {
        this.salesman = salesman;
    }
}
