package com.example.demo.DTO;

import java.util.List;

public class EmployeecreateDto {
	 private Long id; 
	  private String employeeName;
	  private String department;
	  private String bankName;
	  private long bankAcNo;
	  private long uanNo;
	  private String location;
	  private List<PayDto> payslips;
	  
	  public Long getId() {
		return id;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public String getDepartment() {
		return department;
	}

	public String getBankName() {
		return bankName;
	}

	public long getBankAcNo() {
		return bankAcNo;
	}

	public long getUanNo() {
		return uanNo;
	}

	public String getLocation() {
		return location;
	}

	public List<PayDto> getPayslips() {
		return payslips;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public void setBankAcNo(long bankAcNo) {
		this.bankAcNo = bankAcNo;
	}

	public void setUanNo(long uanNo) {
		this.uanNo = uanNo;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public void setPayslips(List<PayDto> payslips) {
		this.payslips = payslips;
	}
}
