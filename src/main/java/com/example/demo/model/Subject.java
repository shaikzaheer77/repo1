package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "subjects")
public class Subject {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String subjectname;
	private  double marks;
	private double subjectpercentage;
	
	
	
    @ManyToOne
    @JoinColumn(name = "students_id") 
    @JsonBackReference
    private Students students;
    
	public String getSubjectname() {
		return subjectname;
	}

	public double getMarks() {
		return marks;
	}

	public double getSubjectpercentage() {
		return subjectpercentage;
	}

	public Students getStudents() {
		return students;
	}

	public void setSubjectname(String subjectname) {
		this.subjectname = subjectname;
	}

	public void setMarks(double marks) {
		this.marks = marks;
	}

	public void setSubjectpercentage(double subjectpercentage) {
		this.subjectpercentage = subjectpercentage;
	}

	public void setStudents(Students students) {
		this.students = students;
	}	
}
