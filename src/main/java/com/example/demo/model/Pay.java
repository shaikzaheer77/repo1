package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "NEW_PAYSLIP")
public class Pay {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "pay_month")
    private String month;
    @Column(name = "pay_year") 
    private int year;
    private double grossearnings;
    private double grossdeduction;
    private double subTotal;

    @OneToOne(mappedBy = "pay", cascade = CascadeType.ALL)
    @JsonManagedReference
    private Earningdetails earningdetails;

    @ManyToOne
    @JoinColumn(name = "EMPLOYEE_ID")
    @JsonBackReference
    private Employee employee;


	public Long getId() {
		return id;
	}

	public String getMonth() {
		return month;
	}

	public int getYear() {
		return year;
	}

	public double getGrossearnings() {
		return grossearnings;
	}

	public double getGrossdeduction() {
		return grossdeduction;
	}

	public double getSubTotal() {
		return subTotal;
	}

	public Earningdetails getEarningdetails() {
		return earningdetails;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public void setGrossearnings(double grossearnings) {
		this.grossearnings = grossearnings;
	}

	public void setGrossdeduction(double grossdeduction) {
		this.grossdeduction = grossdeduction;
	}

	public void setSubTotal(double subTotal) {
		this.subTotal = subTotal;
	}

	public void setEarningdetails(Earningdetails earningdetails) {
		this.earningdetails = earningdetails;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}        
}