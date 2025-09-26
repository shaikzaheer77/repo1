package com.example.demo.DTO;

import com.example.demo.model.Customer;

public class CustomerDTO {

    private Long id;
    private String name;
    private String contact;
    private String state;
    private String gst_in;
    private String drug_licence;
    private String drug_type;
    private Double opening_balance;

    // Constructors
    public CustomerDTO() {}

    public CustomerDTO(Customer customer) {
        this.id = customer.getId();
        this.name = customer.getName();
        this.contact = customer.getContact();
        this.state = customer.getState();
        this.gst_in = customer.getGstIn();
        this.opening_balance = customer.getopening_balance();
    }

    // Getters & Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getGst_in() {
        return gst_in;
    }

    public void setGst_in(String gst_in) {
        this.gst_in = gst_in;
    }

    public String getDrug_licence() {
        return drug_licence;
    }

    public void setDrug_licence(String drug_licence) {
        this.drug_licence = drug_licence;
    }

    public String getDrug_type() {
        return drug_type;
    }

    public void setDrug_type(String drug_type) {
        this.drug_type = drug_type;
    }

    public Double getOpening_balance() {
        return opening_balance;
    }

    public void setOpening_balance(Double opening_balance) {
        this.opening_balance = opening_balance;
    }


}
