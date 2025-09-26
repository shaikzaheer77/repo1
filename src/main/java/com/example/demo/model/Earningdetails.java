package com.example.demo.model;


import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;

@Entity
@Table(name = "NEW_EARNING_DETAILS")
public class Earningdetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double basicPay;
    private double houseRentAllowance;
    private double mealAllowance;
    private double pfEmployeeCount;
    private double esi;
    @Column(name = "SHIFT_ALLOWANCE_PER_SHIFT")
	private double shiftAllowancepershift;
    private double overtimeAllowanceperhour;
    private int noOfNightShiftUnits;
    private int noOfOvertimeUnits;
    private double shiftAllowance;
    private double overtimeAllowance;
    
    
	@OneToOne
    @JoinColumn(name = "pay_id")
	@JsonBackReference(value = "pay-earning")
    private Pay pay;

    public double getShiftAllowancepershift() {
		return shiftAllowancepershift;
	}

	public double getOvertimeAllowanceperhour() {
		return overtimeAllowanceperhour;
	}

	public double getShiftAllowance() {
		return shiftAllowance;
	}

	public double getOvertimeAllowance() {
		return overtimeAllowance;
	}

	public void setShiftAllowancepershift(double shiftAllowancepershift) {
		this.shiftAllowancepershift = shiftAllowancepershift;
	}

	public void setOvertimeAllowanceperhour(double overtimeAllowanceperhour) {
		this.overtimeAllowanceperhour = overtimeAllowanceperhour;
	}

	public void setShiftAllowance(double shiftAllowance) {
		this.shiftAllowance = shiftAllowance;
	}

	public void setOvertimeAllowance(double overtimeAllowance) {
		this.overtimeAllowance = overtimeAllowance;
	}

	public Long getId() {
		return id;
	}

	public double getBasicPay() {
		return basicPay;
	}

	public double getHouseRentAllowance() {
		return houseRentAllowance;
	}

	public double getMealAllowance() {
		return mealAllowance;
	}

	public double getPfEmployeeCount() {
		return pfEmployeeCount;
	}

	public double getEsi() {
		return esi;
	}


	public int getNoOfNightShiftUnits() {
		return noOfNightShiftUnits;
	}

	public int getNoOfOvertimeUnits() {
		return noOfOvertimeUnits;
	}

	public Pay getPayslip() {
		return pay;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setBasicPay(double basicPay) {
		this.basicPay = basicPay;
	}

	   public Pay getPay() {
			return pay;
		}

		public void setPay(Pay pay) {
			this.pay = pay;
		}
	public void setHouseRentAllowance(double houseRentAllowance) {
		this.houseRentAllowance = houseRentAllowance;
	}

	public void setMealAllowance(double mealAllowance) {
		this.mealAllowance = mealAllowance;
	}

	public void setPfEmployeeCount(double pfEmployeeCount) {
		this.pfEmployeeCount = pfEmployeeCount;
	}

	public void setEsi(double esi) {
		this.esi = esi;
	}

	public void setNoOfNightShiftUnits(int noOfNightShiftUnits) {
		this.noOfNightShiftUnits = noOfNightShiftUnits;
	}

	public void setNoOfOvertimeUnits(int noOfOvertimeUnits) {
		this.noOfOvertimeUnits = noOfOvertimeUnits;
	}

	public void setPayslip(Pay pay) {
		this.pay = pay;
	}

}

