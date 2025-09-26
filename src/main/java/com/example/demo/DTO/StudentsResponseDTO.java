package com.example.demo.DTO;
import java.util.List;

public class StudentsResponseDTO {
    private Long id;
    private String studentname;
    private long  age;
    private long hallticketno; 
    private double totalmarks;
    private double totalpercentage;
    
    private List<SubjectResponseDTO> subjects;
    public Long getId() {
		return id;
	}
	public String getStudentname() {
		return studentname;
	}
	public long getAge() {
		return age;
	}
	public long getHallticketno() {
		return hallticketno;
	}
	public double getTotalmarks() {
		return totalmarks;
	}
	public double getTotalpercentage() {
		return totalpercentage;
	}
	public List<SubjectResponseDTO> getSubjects() {
		return subjects;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public void setStudentname(String studentname) {
		this.studentname = studentname;
	}
	public void setAge(long age) {
		this.age = age;
	}
	public void setHallticketno(long hallticketno) {
		this.hallticketno = hallticketno;
	}
	public void setTotalmarks(double totalmarks) {
		this.totalmarks = totalmarks;
	}
	public void setTotalpercentage(double totalpercentage) {
		this.totalpercentage = totalpercentage;
	}
	public void setSubjects(List<SubjectResponseDTO> subjects) {
		this.subjects = subjects;
	}
	
}
