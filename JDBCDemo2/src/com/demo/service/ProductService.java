package com.demo.service;

import java.util.List;

import com.demo.beans.Product;

public interface ProductService {

	boolean addProduct();

	boolean deleteProductById(int id);

	boolean findByID(int id);

	boolean modifyById(int id, double price, int qty);

	List<Product> displayAll();

	List<Product> displayAllSorted();

}
