package com.demo.beans;

import java.time.LocalDate;
import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

@Entity
@Table(name="EmployeeProj")
public class Employee {
	@Id
	private int id;
	private String eName;
	private LocalDate hiredate;
	private double sal;
	
	@ManyToMany
	Set<Project> pset;
	
	public Employee() {
		super();
	}
	
	public Employee(int id, String eName, LocalDate hiredate, double sal) {
		super();
		this.id = id;
		this.eName = eName;
		this.hiredate = hiredate;
		this.sal = sal;
	}
	
	public Employee(int id, String eName, LocalDate hiredate, double sal, Set<Project> pSet) {
		super();
		this.id = id;
		this.eName = eName;
		this.hiredate = hiredate;
		this.sal = sal;
		this.pset = pSet;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String geteName() {
		return eName;
	}

	public void seteName(String eName) {
		this.eName = eName;
	}

	public LocalDate getHiredate() {
		return hiredate;
	}

	public void setHiredate(LocalDate hiredate) {
		this.hiredate = hiredate;
	}

	public double getSal() {
		return sal;
	}

	public void setSal(double sal) {
		this.sal = sal;
	}
	

	public Set<Project> getpSet() {
		return pset;
	}

	public void setpSet(Set<Project> pSet) {
		this.pset = pSet;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", eName=" + eName + ", hiredate=" + hiredate + ", sal=" + sal + ", pSet=" + pset
				+ "]";
	}

	
}
