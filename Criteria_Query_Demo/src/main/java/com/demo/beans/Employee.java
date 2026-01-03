package com.demo.beans;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Table
@Entity
public class Employee {
	@Id
	@GeneratedValue
	private int id;
	private String eName;
	private double salary;
	private String dept;
	private int age;
	
	
	public Employee() {
		super();
	}
	
	public Employee(int id, String eName, double salary, String dept, int age) {
		super();
		this.id = id;
		this.eName = eName;
		this.salary = salary;
		this.dept = dept;
		this.age = age;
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
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", eName=" + eName + ", salary=" + salary + ", dept=" + dept + ", age=" + age
				+ "]";
	}
	
}
