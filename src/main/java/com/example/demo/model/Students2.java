package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "students2") 
public class Students2 {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	private String studentName;
	private int hallticketNo;
	private Long aadhaarNo;
    private int age;
    private String course;
    private String emailid;
    private Long mobileNo;
    private double percentage;
    
    @ManyToOne
    @JoinColumn(name = "college_id")
    private College college;
    
    
	public Long getId() {
		return id;
	}
	public College getCollege() {
		return college;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public void setCollege(College college) {
		this.college = college;
	}
	public String getStudentName() {
		return studentName;
	}
	public int getHallticketNo() {
		return hallticketNo;
	}
	public Long getAadhaarNo() {
		return aadhaarNo;
	}
	public int getAge() {
		return age;
	}
	public String getCourse() {
		return course;
	}
	public String getEmailid() {
		return emailid;
	}
	public Long getMobileNo() {
		return mobileNo;
	}
	public double getPercentage() {
		return percentage;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public void setHallticketNo(int hallticketNo) {
		this.hallticketNo = hallticketNo;
	}
	public void setAadhaarNo(Long aadhaarNo) {
		this.aadhaarNo = aadhaarNo;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}
	public void setMobileNo(Long mobileNo) {
		this.mobileNo = mobileNo;
	}
	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}
}