package com.example.demo.DTO;

import java.util.ArrayList;
import java.util.List;

import com.example.demo.model.Subject;
import com.fasterxml.jackson.annotation.JsonManagedReference;

public class StudentsDTO {
	private long id;
	private String studentname;
	private long hallticketno;
	private int  age;
	

	 private List<Subject> subjectmemo = new ArrayList<>();
	 
	public long getId() {
		return id;
	}
	public List<Subject> getSubjectmemo() {
		return subjectmemo;
	}
	public void setSubjectmemo(List<Subject> subjectmemo) {
		this.subjectmemo = subjectmemo;
	}
	public String getStudentname() {
		return studentname;
	}
	public long getHallticketno() {
		return hallticketno;
	}
	public int getAge() {
		return age;
	}
	public void setId(long id) {
		this.id = id;
	}
	public void setStudentname(String studentname) {
		this.studentname = studentname;
	}
	public void setHallticketno(long hallticketno) {
		this.hallticketno = hallticketno;
	}
	public void setAge(int age) {
		this.age = age;
	}

}
