package com.demo.service;

import java.util.List;

import com.demo.beans.Product;
import com.demo.beans.User;
import com.demo.dao.ProductDao;
import com.demo.dao.ProductDaoImple;

public class ProductServiceImple implements ProductService{
	ProductDao pDao = null;
	
	public ProductServiceImple()
	{
		pDao = new ProductDaoImple();
	}
	@Override
	public User validateUser(String userName, String password) {
		
		return pDao.validateUser(userName,password);
	}
	@Override
	public User reValidateUser(String userName, String email) {
		return pDao.reValidateUser(userName,email);
	}
	@Override
	public List<Integer> getAllCategory() {
		return pDao.getAllCategory();
	}
	@Override
	public boolean updatePassword(String email, String uName,String password) {
		return pDao.updatePassword(email,uName,password);
	}
	@Override
	public boolean registerUser(String uname, String password, String email, String role) {
		
		return pDao.registerUser(uname,password,email,role);
	}
	@Override
	public List<Product> getProducts(int cid) {
		return pDao.getProducts(cid);
	}

}
