package com.demo.beans;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="UserData")
public class User {
@Id
private int uid;
private String email;
private String username;

public User() {
	super();
}

public User(int uid, String email, String username) {
	super();
	this.uid = uid;
	this.email = email;
	this.username = username;
}


public int getUid() {
	return uid;
}

public void setUid(int uid) {
	this.uid = uid;
}

public String getEmail() {
	return email;
}

public void setEmail(String email) {
	this.email = email;
}

public String getUsername() {
	return username;
}
public void setUsername(String username) {
	this.username = username;
}



}
