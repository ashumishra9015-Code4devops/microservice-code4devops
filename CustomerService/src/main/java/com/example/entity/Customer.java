package com.example.entity;

import java.io.Serializable;

import org.springframework.boot.autoconfigure.amqp.RabbitConnectionDetails.Address;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="Customer")
public class Customer implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer kycId;
	@Column(name = "Customer_Name", length=100)
	private String name;
	@Column(name = "Customer_Email", length=100)
	private String email;
	@Column(name = "Customer_Mobile", length=100)
	private String mobile;
	
	

	/*
	 * @ManyToOne(cascade = {CascadeType.ALL})
	 * 
	 * @JoinColumn(name = "address_id", referencedColumnName = "id") private Address
	 * address;
	 */
	
	public Integer getKycId() {
		return kycId;
	}
	public void setKycId(Integer kycId) {
		this.kycId = kycId;
	}

	/*
	 * public Address getAddress() { return address; } public void
	 * setAddress(Address address) { this.address = address; }
	 */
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
