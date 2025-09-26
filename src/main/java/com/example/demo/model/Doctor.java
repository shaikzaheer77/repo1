package com.example.demo.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "DOCTORS4")
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonProperty("doctor_name")
    private String doctorName;
    
    private String specialization;
    
    @JsonProperty("contact_number")
    private String contactNumber;

    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
    private List<Sale> sales; 

    // ✅ Required by JPA and Jackson
    public Doctor() {}

    // ✅ Optional: Helps map {"id": 33} automatically
    public Doctor(Long id) {
        this.id = id;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public String getName() {
        return doctorName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public String getMobile() {
        return contactNumber;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.doctorName = name;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public void setMobile(String mobile) {
        this.contactNumber = mobile;
    }
}
