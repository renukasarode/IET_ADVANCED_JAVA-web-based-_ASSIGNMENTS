package com.demo.test;

import java.util.List;
import java.util.Scanner;

import com.demo.beans.Product;
import com.demo.dao.DBUtilConnection;
import com.demo.service.ProductService;
import com.demo.service.ProductServiceImple;

public class ProductTest {

	public static void main(String[] args) {
		ProductService pSer = new ProductServiceImple();
		Scanner sc = new Scanner(System.in);
		int choice =0;
		
		do {
			System.out.println("1:Add new Product \n"
					+ "2:delete product \n"
					+ "3:modify product \n"
					+ "4:find by id \n"
					+ "5:display all\n"
					+ "6:display in sorted order \n"
					+ "7:exit");
			choice = sc.nextInt();
			switch(choice)
			{
			case 1->{
				boolean status = pSer.addProduct();
				if(status)
				{
					System.out.println("Product added Successfully");
				}
				else
				{
					System.out.println("not added");
				}
			}
			case 2->{
				System.out.println("Enter the id of the product");
				int id = sc.nextInt();
				boolean status = pSer.deleteProductById(id);
				if(status)
				{
					System.out.println("deleted successfully...");
				}
				else
				{
					System.out.println("not deleted");
				}
				
			}
			case 3->{
				System.out.println("enter the id of product");
				int id = sc.nextInt();
				System.out.println("enter the price");
				double price = sc.nextDouble();
				System.out.println("enter the qty");
				int qty = sc.nextInt();
			boolean status = pSer.modifyById(id,price,qty);
			if(status)
			{
				System.out.println("the product is modified");
			}
			else
			{
				System.out.println("not avilable");
			}
			}
			case 4->{
				System.out.println("Enter the id of the product");
				int id = sc.nextInt();
				boolean status = pSer.findByID(id);
				if(status)
				{
					System.out.println("the product is available");
				}
				else
				{
					System.out.println("not avilable");
				}
			}
			case 5 ->{
				List<Product> pList = pSer.displayAll();
				if(pList!=null && !pList.isEmpty())
				{
					pList.forEach(System.out::println);
				}
				else
				{
					System.out.println("not found");
				}
				
			}
			case 6 ->{
				List<Product> pList = pSer.displayAllSorted();
				if(pList!=null && !pList.isEmpty())
				{
					pList.forEach(System.out::println);
				}
				else
				{
					System.out.println("not found");
				}
			}
			case 7 ->{
				sc.close();
				DBUtilConnection.closeConnection();
				System.out.println("CONNECTION CLOSE SUCCESSFULLY......");
				System.out.println("Thank you for visiting....");
			}
			}
			
		}while(choice!=7);

	}

}
