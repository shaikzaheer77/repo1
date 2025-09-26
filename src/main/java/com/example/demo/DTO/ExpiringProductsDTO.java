package com.example.demo.DTO;

import java.time.LocalDate;

public class ExpiringProductsDTO {

	
	private LocalDate expired;
	private LocalDate expiring1;
	private LocalDate expiring2;
	private Long count;	
	
	
	public ExpiringProductsDTO() {}
	public ExpiringProductsDTO(LocalDate expired,Long count,LocalDate expiring1,LocalDate expiring2 ) {
		this.expired = expired;
		this.count = count;
		this.expiring1 = expiring1;
		this.expiring2 = expiring2;
		
	}
	public LocalDate getExpired() {
		return expired;
	}
	public LocalDate getExpiring1() {
		return expiring1;
	}
	public Long getCount() {
		return count;
	}
	public void setExpired(LocalDate expired) {
		this.expired = expired;
	}
	public void setExpiring1(LocalDate expiring1) {
		this.expiring1 = expiring1;
	}
	public void setCount(Long count) {
		this.count = count;
	}
	public LocalDate getExpiring2() {
		return expiring2;
	}
	public void setExpiring2(LocalDate expiring2) {
		this.expiring2 = expiring2;
	}

	
}
