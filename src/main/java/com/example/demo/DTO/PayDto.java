package com.example.demo.DTO;

public class PayDto {
	    private Long id;
	    private String month;
	    private int year;
	    private double grossearnings;
	    private double grossdeduction;
	    private double subTotal;
	    
	    
		public double getGrossearnings() {
			return grossearnings;
		}

		public double getGrossdeduction() {
			return grossdeduction;
		}

		public double getSubTotal() {
			return subTotal;
		}

		public void setGrossearnings(double grossearnings) {
			this.grossearnings = grossearnings;
		}

		public void setGrossdeduction(double grossdeduction) {
			this.grossdeduction = grossdeduction;
		}

		public void setSubTotal(double subTotal) {
			this.subTotal = subTotal;
		}

		private EarningdetailsDto earnings;

		
    public Long getId() {
			return id;
		}

		public String getMonth() {
			return month;
		}

		public int getYear() {
			return year;
		}

		public EarningdetailsDto getEarnings() {
			return earnings;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public void setMonth(String month) {
			this.month = month;
		}

		public void setYear(int year) {
			this.year = year;
		}

		public void setEarnings(EarningdetailsDto earnings) {
			this.earnings = earnings;
		}



}


   