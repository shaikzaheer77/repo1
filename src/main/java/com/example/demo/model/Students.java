package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;

import com.example.demo.DTO.SubjectDTO;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;


@Entity
@Table(name = "students")
public class Students {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;
	private String studentname;
	private long hallticketno;
	private long  age;
	private double totalmarks;
	private double  totalpercentage;
	
	
	@OneToMany(mappedBy = "students", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonManagedReference
	 private List<Subject> subjectmemo = new ArrayList<>();
	 
	    public void setSubjectmemo(List<Subject> subjectmemo) {
	        this.subjectmemo = subjectmemo;
	    }
	    public List<Subject> getSubjectmemo() {
	        return subjectmemo;
	    }

    public Long getId() {
		return id;
	}

	public String getStudentname() {
		return studentname;
	}

	public long getHallticketno() {
		return hallticketno;
	}

	public long getAge() {
		return age;
	}

	public double getTotalmarks() {
		return totalmarks;
	}

	public double getTotalpercentage() {
		return totalpercentage;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setStudentname(String studentname) {
		this.studentname = studentname;
	}

	public void setHallticketno(long hallticketno) {
		this.hallticketno = hallticketno;
	}

	public void setAge(long age) {
		this.age = age;
	}

	public void setTotalmarks(double totalmarks) {
		this.totalmarks = totalmarks;
	}

	public void setTotalpercentage(double totalpercentage) {
		this.totalpercentage = totalpercentage;
	}
}
