package com.demo.dao;

import java.util.List;

import com.demo.beans.Product;

public interface ProductDao {

	boolean saveProduct(Product p);

	boolean searchById(int id);

	boolean deleteProduct(int id);

	boolean updateById(int id, double price, int qty);

	List<Product> findAll();

	List<Product> findAllSorted();

}
