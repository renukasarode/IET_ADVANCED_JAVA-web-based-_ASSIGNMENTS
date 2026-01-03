package com.demo.service;

import java.util.List;

import com.demo.bean.Product;
import com.demo.dao.AddProductDao;
import com.demo.dao.AddProductDaoImple;

public class AddProductServiceImple implements AddProductService {
	AddProductDao aDao = null;
	
	public AddProductServiceImple()
	{
		aDao= new AddProductDaoImple();
	}
	@Override
	public boolean addProduct(Product pObj) {
	
		return aDao.addProduct(pObj);
	}
	@Override
	public List<Product> getAllProducts() {
		
		return aDao.getAllProduct();
	}
	@Override
	public Product getProductById(int pid) {
		return aDao.getProductById(pid);
	}
	@Override
	public boolean updateProduct(Product pObj) {
		return aDao.updateProduct(pObj);
	}
	@Override
	public boolean deleteProductById(int id) {
		return aDao.deleteByProductID(id);
		
	}

}
