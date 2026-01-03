package com.demo.beans;

import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.MappedSuperclass;
import javax.persistence.Table;

@Entity
@Table(name="My_Product")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public class Product {
	@Id
	private int pid;
	private String pName;
	private int qnt;
	private double price;
	private LocalDate mfgDate;
	
	public Product() {
		super();
	}

	public Product(int pid, String pName, int qnt, double price, LocalDate mfgDate) {
		super();
		this.pid = pid;
		this.pName = pName;
		this.qnt = qnt;
		this.price = price;
		this.mfgDate = mfgDate;
	}

	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	public String getpName() {
		return pName;
	}

	public void setpName(String pName) {
		this.pName = pName;
	}

	public int getQnt() {
		return qnt;
	}

	public void setQnt(int qnt) {
		this.qnt = qnt;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public LocalDate getMfgDate() {
		return mfgDate;
	}

	public void setMfgDate(LocalDate mfgDate) {
		this.mfgDate = mfgDate;
	}

	@Override
	public String toString() {
		return "Product [pid=" + pid + ", pName=" + pName + ", qnt=" + qnt + ", price=" + price + ", mfgDate=" + mfgDate
				+ "]";
	}
}