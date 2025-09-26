package com.example.demo.DTO;

import java.util.List;

public class GstSubmissionDTO {
    private int year;
    private int month;
    private double totalCgst;
    private double totalSgst;
    private double totalIgst;
    private double totalTaxableAmount;
    private double totalInvoiceAmount;
    
    
    private List<GstInvoiceDTO> invoices;
	public int getYear() {
		return year;
	}
	public int getMonth() {
		return month;
	}
	public double getTotalCgst() {
		return totalCgst;
	}
	public double getTotalSgst() {
		return totalSgst;
	}
	public double getTotalIgst() {
		return totalIgst;
	}
	public double getTotalTaxableAmount() {
		return totalTaxableAmount;
	}
	public double getTotalInvoiceAmount() {
		return totalInvoiceAmount;
	}
	public List<GstInvoiceDTO> getInvoices() {
		return invoices;
	}
	public void setYear(int year) {
		this.year = year;
	}
	public void setMonth(int month) {
		this.month = month;
	}
	public void setTotalCgst(double totalCgst) {
		this.totalCgst = totalCgst;
	}
	public void setTotalSgst(double totalSgst) {
		this.totalSgst = totalSgst;
	}
	public void setTotalIgst(double totalIgst) {
		this.totalIgst = totalIgst;
	}
	public void setTotalTaxableAmount(double totalTaxableAmount) {
		this.totalTaxableAmount = totalTaxableAmount;
	}
	public void setTotalInvoiceAmount(double totalInvoiceAmount) {
		this.totalInvoiceAmount = totalInvoiceAmount;
	}
	public void setInvoices(List<GstInvoiceDTO> invoices) {
		this.invoices = invoices;
	}


    
    
}
