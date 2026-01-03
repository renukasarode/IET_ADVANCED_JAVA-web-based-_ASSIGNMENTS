package com.demo.beans;

import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="Employee2")
public class Employee {
	@Id
	private int id;
	private String eName;
	private LocalDate hiredate;
	private double sal;
	
	@ManyToOne(fetch = FetchType.LAZY)
	private Department dept;
	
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

	public Employee(int id, String eName, LocalDate hiredate, double sal, Department dept) {
		super();
		this.id = id;
		this.eName = eName;
		this.hiredate = hiredate;
		this.sal = sal;
		this.dept = dept;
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

	public Department getDept() {
		return dept;
	}

	public void setDept(Department dept) {
		this.dept = dept;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", eName=" + eName + ", hiredate=" + hiredate + ", sal=" + sal + ", dept=" + dept
				+ "]";
	}
}
