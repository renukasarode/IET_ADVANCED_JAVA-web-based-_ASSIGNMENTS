package com.demo.beans;

import java.time.LocalDate;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Table;
@Entity
@DiscriminatorValue("NonPerishable")
public class NonPerishableProduct extends Product{
	private int guarantee;

	public NonPerishableProduct() {
		super();
	}

	public NonPerishableProduct(int guarantee) {
		super();
		this.guarantee = guarantee;
	}

	public NonPerishableProduct(int pid, String pName, int qnt, double price, LocalDate mfgDate,int guarantee) {
		super(pid, pName, qnt, price, mfgDate);
		this.guarantee = guarantee;
	}

	@Override
	public String toString() {
		return "NonPerishableProduct [guarantee=" + guarantee + ", Product=" + super.toString() + "]";
	}

}
