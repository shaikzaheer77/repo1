package com.example.demo.DTO;

public class CalcDTO {
    private Double freightCharges;
    private Double billDiscount;
    private Double roundOff;
    private Double totalPaid;
	public Double getFreightCharges() {
		return freightCharges;
	}
	public Double getBillDiscount() {
		return billDiscount;
	}
	public Double getRoundOff() {
		return roundOff;
	}
	public Double getTotalPaid() {
		return totalPaid;
	}
	public void setFreightCharges(Double freightCharges) {
		this.freightCharges = freightCharges;
	}
	public void setBillDiscount(Double billDiscount) {
		this.billDiscount = billDiscount;
	}
	public void setRoundOff(Double roundOff) {
		this.roundOff = roundOff;
	}
	public void setTotalPaid(Double totalPaid) {
		this.totalPaid = totalPaid;
	}


}
