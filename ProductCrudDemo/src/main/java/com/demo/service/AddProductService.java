package com.demo.service;

import java.util.List;

import com.demo.bean.Product;

public interface AddProductService {

	boolean addProduct(Product pObj);

	List<Product> getAllProducts();

	Product getProductById(int pid);

	boolean updateProduct(Product pObj);

	boolean deleteProductById(int id);

}
