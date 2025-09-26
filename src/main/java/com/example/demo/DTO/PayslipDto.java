package com.example.demo.DTO;

public class PayslipDto {
    private Long employeeId;
    private String month;
    private int year;
    private EarningsDto earnings;
	public Long getEmployeeId() {
		return employeeId;
	}
	public String getMonth() {
		return month;
	}
	public int getYear() {
		return year;
	}
	public EarningsDto getEarnings() {
		return earnings;
	}
	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}
	public void setMonth(String month) {
		this.month = month;
	}
	public void setYear(int year) {
		this.year = year;
	}
	public void setEarnings(EarningsDto earnings) {
		this.earnings = earnings;
	}

}
	 