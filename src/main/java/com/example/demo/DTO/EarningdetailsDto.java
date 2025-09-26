package com.example.demo.DTO;

public class EarningdetailsDto {

    private double basicPay;
    private double houseRentAllowance;
    private double mealAllowance;
    private double pfEmployeeCount;
    private double esi;
    private double shiftAllowancepershift;
    private double overtimeAllowanceperhour;
    private int noOfNightShiftUnits;
    private int noOfOvertimeUnits;
    
    private double shiftAllowance;
    private double overtimeAllowance;
    
	public double getShiftAllowance() {
		return shiftAllowance;
	}
	public double getOvertimeAllowance() {
		return overtimeAllowance;
	}
	public void setShiftAllowance(double shiftAllowance) {
		this.shiftAllowance = shiftAllowance;
	}
	public void setOvertimeAllowance(double overtimeAllowance) {
		this.overtimeAllowance = overtimeAllowance;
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
	public double getShiftAllowancepershift() {
		return shiftAllowancepershift;
	}
	public double getOvertimeAllowanceperhour() {
		return overtimeAllowanceperhour;
	}
	public int getNoOfNightShiftUnits() {
		return noOfNightShiftUnits;
	}
	public int getNoOfOvertimeUnits() {
		return noOfOvertimeUnits;
	}
	public void setBasicPay(double basicPay) {
		this.basicPay = basicPay;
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
	public void setShiftAllowancepershift(double shiftAllowancepershift) {
		this.shiftAllowancepershift = shiftAllowancepershift;
	}
	public void setOvertimeAllowanceperhour(double overtimeAllowanceperhour) {
		this.overtimeAllowanceperhour = overtimeAllowanceperhour;
	}
	public void setNoOfNightShiftUnits(int noOfNightShiftUnits) {
		this.noOfNightShiftUnits = noOfNightShiftUnits;
	}
	public void setNoOfOvertimeUnits(int noOfOvertimeUnits) {
		this.noOfOvertimeUnits = noOfOvertimeUnits;
	}

}