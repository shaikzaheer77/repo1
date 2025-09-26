package com.example.demo.model;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "NEW_EMPLOYEE")
public class Employee {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id; 												
  private String employeeName;
  private String department;
  private String bankName;
  private long bankAcNo;
  private long uanNo;
  private String location;

  @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
  @JsonManagedReference(value = "employee-pays")
  private List<Pay> payslips;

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

public List<Pay> getPayslips() {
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


public void setPayslips(List<Pay> payslips) {
	this.payslips = payslips;
}
}