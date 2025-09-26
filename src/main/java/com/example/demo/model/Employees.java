package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "NEW_EMPLOYEE")
public class Employees {
	  @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
		  private Long id;
	     private String name;
		private String email;
	  private Integer salary;


	  
	  public Employees() {}
	  public Employees(String name, String email,String salary) {
		    this.name = name;
		    this.email = email;
	  }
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
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Integer getSalary() {
		return salary;
	}
	public void setSalary(Integer salary) {
		this.salary = salary;
	}

	  
	  
	  }

