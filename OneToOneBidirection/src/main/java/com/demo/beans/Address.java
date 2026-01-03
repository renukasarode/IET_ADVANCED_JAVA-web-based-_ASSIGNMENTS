package com.demo.beans;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name="Add2")
public class Address {
	@Id
	@GeneratedValue
	private int aid;
	private String city;
	private String street;
	private String pinCode;
	
	@OneToOne(mappedBy = "add",fetch = FetchType.LAZY)
	private User u;
	
	public Address() {
		super();
	}
	
	public Address(int aid, String city, String street, String pinCode) {
		super();
		this.aid = aid;
		this.city = city;
		this.street = street;
		this.pinCode = pinCode;
	}
	
	public Address(String city, String street, String pinCode) {
		super();
		this.city = city;
		this.street = street;
		this.pinCode = pinCode;
	}
	
	public Address(String city, String street, String pinCode,User u) {
		super();
		this.city = city;
		this.street = street;
		this.pinCode = pinCode;
		this.u=u;
	}

	public int getAid() {
		return aid;
	}

	public void setAid(int aid) {
		this.aid = aid;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getPinCode() {
		return pinCode;
	}

	public void setPinCode(String pinCode) {
		this.pinCode = pinCode;
	}
	
	public User getU() {
		return u;
	}

	public void setU(User u) {
		this.u = u;
	}

	@Override
	public String toString() {
		return "Address [aid=" + aid + ", city=" + city + ", street=" + street + ", pinCode=" + pinCode + "]";
	}
	
}
