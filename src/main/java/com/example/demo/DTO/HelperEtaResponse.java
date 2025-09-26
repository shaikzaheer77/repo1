package com.example.demo.DTO;

import java.time.LocalDateTime;

import com.example.demo.model.Helper;

public class HelperEtaResponse {
    private Long helperId;
    private String helperName;
    private String contact;
    private LocalDateTime eta;

    public HelperEtaResponse(Helper helper, LocalDateTime eta) {
        this.helperId = helper.getId();
        this.helperName = helper.getName();
        this.contact = helper.getContact();
        this.eta = eta;
    }

	public Long getHelperId() {
		return helperId;
	}

	public String getHelperName() {
		return helperName;
	}

	public String getContact() {
		return contact;
	}

	public LocalDateTime getEta() {
		return eta;
	}

	public void setHelperId(Long helperId) {
		this.helperId = helperId;
	}

	public void setHelperName(String helperName) {
		this.helperName = helperName;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public void setEta(LocalDateTime eta) {
		this.eta = eta;
	}





}
