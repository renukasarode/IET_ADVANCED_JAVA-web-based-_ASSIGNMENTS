package com.demo.bean;

public class MyUser {
private int uid;
private String uname;
private String email;
private Address addr;
public MyUser() {
	super();
	System.out.println("in default of myuser");
}
public MyUser(int uid, String uname, String email, Address addr) {
	super();
	this.uid = uid;
	this.uname = uname;
	this.email = email;
	this.addr = addr;
	System.out.println("in parameterised of the myuser");
}
public int getUid() {
	return uid;
}
public void setUid(int uid) {
	this.uid = uid;
}
public String getUname() {
	return uname;
}
public void setUname(String uname) {
	this.uname = uname;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public Address getAddr() {
	return addr;
}
public void setAddr(Address addr) {
	this.addr = addr;
}
@Override
public String toString() {
	return "MyUser [uid=" + uid + ", uname=" + uname + ", email=" + email + ", addr=" + addr + "]";
}


}
