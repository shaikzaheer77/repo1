package com.example.demo.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Salesman {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String salesman;
    private String mobile;
    private String email;

    @OneToMany(mappedBy = "salesman", cascade = CascadeType.ALL)
    private List<Sale> sales;

    // ✅ Default constructor required by JPA and Jackson
    public Salesman() {
    }

    // ✅ Constructor used for JSON deserialization (e.g. {"id": 65})
    public Salesman(Long id) {
        this.id = id;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getsalesman() {
        return salesman;
    }

    public void setsalesman(String salesman) {
        this.salesman = salesman;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Sale> getSales() {
        return sales;
    }

    public void setSales(List<Sale> sales) {
        this.sales = sales;
    }
}
