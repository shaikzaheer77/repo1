package com.example.demo.model;

import jakarta.persistence.*;

@Entity
public class Cricketers {
	
	  @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  private long id;
	     private String name;
		private int jerseyno;
	   private String salary;
	   private String role;
	   private String team;
	   
public Cricketers () {}
	  public Cricketers(Long id,String name, int jerseyno,String salary,String role,String team) {
		    this.id = id;
		    this.name = name;
		    this.jerseyno = jerseyno;
		    this.salary = salary;
		    this.role = role;
			    this.team = team;
	  }
			    
	   
	   
	   
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getJerseyno() {
		return jerseyno;
	}
	public void setJerseyno(int jerseyno) {
		this.jerseyno = jerseyno;
	}
	public String getSalary() {
		return salary;
	}
	public void setSalary(String salary) {
		this.salary = salary;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getTeam() {
		return team;
	}
	public void setTeam(String team) {
		this.team = team;
	}
	  }