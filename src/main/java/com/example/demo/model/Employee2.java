package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "employees2")
public class Employee2 {
	
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String department;
    private Double salary;
    private String location;
    public Long getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getEmail() {
		return email;
	}
	public String getDepartment() {
		return department;
	}
	public Double getSalary() {
		return salary;
	}
	public String getLocation() {
		return location;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public void setSalary(Double salary) {
		this.salary = salary;
	}
	public void setLocation(String location) {
		this.location = location;
	}
}
