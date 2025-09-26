package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "College")
public class College {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	private String collegeName;
	private String collegeLocation;
	
    @OneToMany(mappedBy = "college", cascade = CascadeType.ALL)
    private List<Students2> studentslist;
     
    public College() {}
public  College(Long id,String collegeName,String colegeLocation)	{
	this.id = id;
	this.collegeName = collegeName;
	this.collegeLocation = colegeLocation;
	
}
	public Long getId() {
		return id;
	}
	public String getCollegeName() {
		return collegeName;
	}
	public String getCollegeLocation() {
		return collegeLocation;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public void setCollegeName(String collegeName) {
		this.collegeName = collegeName;
	}
	public void setCollegeLocation(String colegeLocation) {
		this.collegeLocation = colegeLocation;
	}
	

}
