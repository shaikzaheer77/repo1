package com.example.demo.DTO;

public class Student2PerformanceDTO {
    private String studentName;
    private Double percentage;
    private int hallticketNo;
    private String performance;

    public Student2PerformanceDTO(String studentName, Double percentage, int hallticketNo, String performance) {
        this.studentName = studentName;
        this.percentage = percentage;
        this.hallticketNo = hallticketNo;
        this.performance = performance;
    }

    public String getStudentName() {
        return studentName;
    }

    public Double getPercentage() {
        return percentage;
    }

    public int getHallticketNo() {
        return hallticketNo;
    }

    public String getPerformance() {
        return performance;
    }
}

