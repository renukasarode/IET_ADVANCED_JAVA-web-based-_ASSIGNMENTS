package com.demo.beans;

import javax.annotation.processing.Generated;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name="userAdd1")
public class User {
	@Id
	@GeneratedValue
	private int uid;
	private String name;
	private String mobileNo;
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="add_u_id")
	private Address add;
	
	public User() {
		super();
	}

	public User(int uid, String name, String mobileNo) {
		super();
		this.uid = uid;
		this.name = name;
		this.mobileNo = mobileNo;
	}
	

	public User(String name, String mobileNo,Address add) {
		super();
		this.name = name;
		this.mobileNo = mobileNo;
		this.add = add;
	}

	public int getUid() {
		return uid;
	}

	public void setUid(int uid) {
		this.uid = uid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	@Override
	public String toString() {
		return "User [uid=" + uid + ", name=" + name + ", mobileNo=" + mobileNo + "]";
	}
}
