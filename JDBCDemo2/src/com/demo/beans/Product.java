package com.demo.beans;

import java.time.LocalDate;

public class Product {
	private int pid;
	private String pName;
	private int qnt;
	private double price;
	private LocalDate date;
	
	public Product() {
		super();
	}
	
	public Product(int pid, String pName, int qnt, double price, LocalDate date) {
		super();
		this.pid = pid;
		this.pName = pName;
		this.qnt = qnt;
		this.price = price;
		this.date = date;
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
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	
	
	@Override
	public String toString() {
		return "Product [pid=" + pid + ", pName=" + pName + ", qnt=" + qnt + ", price=" + price + ", date=" + date
				+ "]";
	}

}
