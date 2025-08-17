package com.example.dto;

public class CustomerDTO {

	private Integer kycId;
	private String name;
	private String email;
	private String mobile;
	public Integer getKycId() {
		return kycId;
	}
	public void setKycId(Integer kycId) {
		this.kycId = kycId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
}
