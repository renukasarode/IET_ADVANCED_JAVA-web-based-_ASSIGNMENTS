package com.demo.beans;

import java.time.LocalDate;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@DiscriminatorValue("Perishable")
public class PerishableProduct extends Product {
	private LocalDate expDate;

	public PerishableProduct() {
		super();
	}

	public PerishableProduct(LocalDate expDate) {
		super();
		this.expDate = expDate;
	}

	public PerishableProduct(int pid, String pName, int qnt, double price, LocalDate mfgDate,LocalDate expDate) {
		super(pid, pName, qnt, price, mfgDate);
		this.expDate = expDate;
	}

	@Override
	public String toString() {
		return "PerishableProduct [expDate=" + expDate + ", Product=" + super.toString() + "]";
	}

	

}
