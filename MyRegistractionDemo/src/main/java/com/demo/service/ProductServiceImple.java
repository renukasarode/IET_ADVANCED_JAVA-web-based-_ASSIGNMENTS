package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.beans.Product;
import com.demo.dao.ProductDao;

@Service
public class ProductServiceImple implements ProductService{
	@Autowired
    ProductDao pDao;
	@Override
	public List<Product> getAllProducts() {
		return pDao.getAllProducts();
	}
	@Override
	public boolean addProduct(Product p) {
		return pDao.addProduct(p);
	}

}
