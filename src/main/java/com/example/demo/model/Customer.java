package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "CUSTOMERS") 
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String contact;
    private String email;
    private String state;
    private String gstIn;
    private String drugLicence;

    @Column(name = "opening_balance", nullable = true)
    private Double opening_balance;
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getGstIn() { return gstIn; }
    public void setGstIn(String gstIn) { this.gstIn = gstIn; }

    public String getDrugLicence() { return drugLicence; }
    public void setDrugLicence(String drugLicence) { this.drugLicence = drugLicence; }

    public Double getopening_balance() { return opening_balance; }
    public void setopening_balance(Double opening_balance) { this.opening_balance = opening_balance; }


    @Override
    public String toString() {
        return "Customer{id=" + id + ", name='" + name + "', state='" + state + "'}";
    }

}
