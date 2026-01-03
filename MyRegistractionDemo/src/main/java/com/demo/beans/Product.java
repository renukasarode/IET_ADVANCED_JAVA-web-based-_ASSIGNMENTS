package com.demo.beans;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

public class Product {
	
	private int pid;
	private String pname;
	private int qnt;
	private double price;
	@DateTimeFormat(pattern="yyyy-MM-dd")
	private LocalDate mfg;
	private int cid;
	
	
	public Product() {
		super();
	}


	public Product(int pid, String pname, int qnt, double price, LocalDate mfg, int cid) {
		super();
		this.pid = pid;
		this.pname = pname;
		this.qnt = qnt;
		this.price = price;
		this.mfg = mfg;
		this.cid = cid;
	}


	public int getPid() {
		return pid;
	}


	public void setPid(int pid) {
		this.pid = pid;
	}


	public String getPname() {
		return pname;
	}


	public void setPname(String pname) {
		this.pname = pname;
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


	public LocalDate getMfg() {
		return mfg;
	}


	public void setMfg(LocalDate mfg) {
		this.mfg = mfg;
	}


	public int getCid() {
		return cid;
	}


	public void setCid(int cid) {
		this.cid = cid;
	}


	@Override
	public String toString() {
		return "Product [pid=" + pid + ", pname=" + pname + ", qnt=" + qnt + ", price=" + price + ", mfg=" + mfg
				+ ", cid=" + cid + "]";
	}

}
