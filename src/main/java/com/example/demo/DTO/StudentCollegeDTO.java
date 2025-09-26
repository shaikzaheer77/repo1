package com.example.demo.DTO;

public class StudentCollegeDTO {

    private Long studentId;
    private Long aadhaarNo;
    private int age;
    private String course;
    private String emailId;
    private int hallticketNo;
    private Long mobileNo;
    private double percentage;
    private String studentName;
    private Long collegeId;
    private String collegeName;
    private String collegeLocation;

    public StudentCollegeDTO(Long studentId, Long aadhaarNo, int age, String course,
                             String emailId, int hallticketNo, Long mobileNo,
                             double percentage, String studentName,
                             Long collegeId, String collegeName, String collegeLocation) {
        this.studentId = studentId;
        this.aadhaarNo = aadhaarNo;
        this.age = age;
        this.course = course;
        this.emailId = emailId;
        this.hallticketNo = hallticketNo;
        this.mobileNo = mobileNo;
        this.percentage = percentage;
        this.studentName = studentName;
        this.collegeId = collegeId;
        this.collegeName = collegeName;
        this.collegeLocation = collegeLocation;
    }

	public Long getStudentId() {
		return studentId;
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

	public String getEmailId() {
		return emailId;
	}

	public int getHallticketNo() {
		return hallticketNo;
	}

	public Long getMobileNo() {
		return mobileNo;
	}

	public double getPercentage() {
		return percentage;
	}

	public String getStudentName() {
		return studentName;
	}

	public Long getCollegeId() {
		return collegeId;
	}

	public String getCollegeName() {
		return collegeName;
	}

	public String getCollegeLocation() {
		return collegeLocation;
	}

	public void setStudentId(Long studentId) {
		this.studentId = studentId;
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

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public void setHallticketNo(int hallticketNo) {
		this.hallticketNo = hallticketNo;
	}

	public void setMobileNo(Long mobileNo) {
		this.mobileNo = mobileNo;
	}

	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public void setCollegeId(Long collegeId) {
		this.collegeId = collegeId;
	}

	public void setCollegeName(String collegeName) {
		this.collegeName = collegeName;
	}

	public void setCollegeLocation(String collegeLocation) {
		this.collegeLocation = collegeLocation;
	}

}


