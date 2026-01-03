package com.demo.dao;

import java.util.List;

import com.demo.bean.Product;

public interface AddProductDao {

	boolean addProduct(Product pObj);

	List<Product> getAllProduct();

	Product getProductById(int pid);

	boolean updateProduct(Product pObj);

	boolean deleteByProductID(int id);

}
