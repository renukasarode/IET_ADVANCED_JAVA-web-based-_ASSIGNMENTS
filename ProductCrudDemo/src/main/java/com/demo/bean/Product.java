package com.demo.bean;

import java.time.LocalDate;

public class Product {
 private int pid;
 private String ename;
 private int qty;
 private double price;
 private LocalDate expdate;
 private int cid;
public Product() {
	super();
}
public Product(int pid, String ename, int qty, double price, LocalDate expdate, int cid) {
	super();
	this.pid = pid;
	this.ename = ename;
	this.qty = qty;
	this.price = price;
	this.expdate = expdate;
	this.cid = cid;
}
public int getPid() {
	return pid;
}
public void setPid(int pid) {
	this.pid = pid;
}
public String getEname() {
	return ename;
}
public void setEname(String ename) {
	this.ename = ename;
}
public int getQty() {
	return qty;
}
public void setQty(int qty) {
	this.qty = qty;
}
public double getPrice() {
	return price;
}
public void setPrice(double price) {
	this.price = price;
}
public LocalDate getExpdate() {
	return expdate;
}
public void setExpdate(LocalDate expdate) {
	this.expdate = expdate;
}
public int getCid() {
	return cid;
}
public void setCid(int cid) {
	this.cid = cid;
}
@Override
public String toString() {
	return "Product [pid=" + pid + ", ename=" + ename + ", qty=" + qty + ", price=" + price + ", expdate=" + expdate
			+ ", cid=" + cid + "]";
}
 	
}
