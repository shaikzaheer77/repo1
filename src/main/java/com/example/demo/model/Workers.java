package com.example.demo.model;

import jakarta.persistence.*;

@Entity
public class Workers {
	
	  @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
		  private Long id;
	     private String name;
		private String email;
	   private Integer salary;
	   private String position;
	   private String Skills;
	   
public Workers () {}
	  public Workers(Long id,String name, String email,Integer salary,String position,String Skills) {
		    this.id = id;
		    this.name = name;
		    this.email = email;
		    this.salary = salary;
		    this.position = position;
			    this.Skills = Skills;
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
	public String getPosition() {
		return position;
	}
	public void setPosition(String position) {
		this.position = position;
	}
	public String getSkills() {
		return Skills;
	}
	public void setSkills(String skills) {
		Skills = skills;
	}	   
}  

