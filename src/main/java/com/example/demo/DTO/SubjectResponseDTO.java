package com.example.demo.DTO;

public class SubjectResponseDTO {
    private String subjectname;
	private double marks;
    private double subjectpercentage;
    
    public String getSubjectname() {
		return subjectname;
	}
	public double getMarks() {
		return marks;
	}
	public double getSubjectpercentage() {
		return subjectpercentage;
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

}

