package com.demo.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

import com.demo.beans.Product;
import com.demo.dao.ProductDao;
import com.demo.dao.ProductDaoImple;

public class ProductServiceImple implements ProductService{
	ProductDao pdao =null;
	public ProductServiceImple()
	{
		pdao= new ProductDaoImple();
	}

	@Override
	public boolean addProduct() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the id of the product");
		int pid= sc.nextInt();
		System.out.println("Enter the name of product");
		String pName = sc.next();
		System.out.println("Enter the quantity of the product");
		int qnt = sc.nextInt();
		System.out.println("Enter the price of the product");
		double price = sc.nextDouble();
		System.out.println("Enter the Manufacturing Date in the format dd/mm/yyyy");
		String date = sc.next();
		//LocalDate ldt=LocalDate.parse(dt,DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		LocalDate ldt = LocalDate.parse(date,DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		Product p = new Product(pid,pName,qnt,price,ldt);
		
		return pdao.saveProduct(p);
	}

	@Override
	public boolean deleteProductById(int id) {
		
		return pdao.deleteProduct(id);
	}

	@Override
	public boolean findByID(int id) {
		return pdao.searchById(id);
	}

	@Override
	public boolean modifyById(int id, double price, int qty) {
		
		return pdao.updateById(id,price,qty);
	}

	@Override
	public List<Product> displayAll() {
	
		return pdao.findAll();
	}

	@Override
	public List<Product> displayAllSorted() {
		
		return pdao.findAllSorted();
	}

}
