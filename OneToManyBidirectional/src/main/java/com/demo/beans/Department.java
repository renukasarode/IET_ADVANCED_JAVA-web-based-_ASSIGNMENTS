package com.demo.beans;

import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name="Dept2")
public class Department {
	@Id
	private int did;
	private String dName;
	private String dLoc;
	
	@OneToMany(mappedBy = "dept")
	private Set<Employee> eSet;

	public Department() {
		super();
	}

	public Department(int did, String dName, String dLoc, Set<Employee> eSet) {
		super();
		this.did = did;
		this.dName = dName;
		this.dLoc = dLoc;
		this.eSet = eSet;
	}

	public Department(int did, String dName, String dLoc) {
		super();
		this.did = did;
		this.dName = dName;
		this.dLoc = dLoc;
	}

	public int getDid() {
		return did;
	}

	public void setDid(int did) {
		this.did = did;
	}

	public String getdName() {
		return dName;
	}

	public void setdName(String dName) {
		this.dName = dName;
	}

	public String getdLoc() {
		return dLoc;
	}

	public void setdLoc(String dLoc) {
		this.dLoc = dLoc;
	}

	public Set<Employee> geteSet() {
		return eSet;
	}

	public void seteSet(Set<Employee> eSet) {
		this.eSet = eSet;
	}

	@Override
	public String toString() {
		return "Department [did=" + did + ", dName=" + dName + ", dLoc=" + dLoc + ", eSet=" + eSet + "]";
	}
}
