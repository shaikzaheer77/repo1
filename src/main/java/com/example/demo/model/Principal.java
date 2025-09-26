package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Principal {

    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String name;
	private long hallticketno;
	private double marks;
	private double percentage;
	
	public long getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public long getHallticketno() {
		return hallticketno;
	}
	public double getMarks() {
		return marks;
	}
	public double getPercentage() {
		return percentage;
	}
	public void setId(long id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setHallticketno(long hallticketno) {
		this.hallticketno = hallticketno;
	}
	public void setMarks(double marks) {
		this.marks = marks;
	}
	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}
	
	}