package com.demo.dao;

import java.util.List;

import com.demo.beans.Product;
import com.demo.beans.User;

public interface ProductDao {

	User validateUser(String userName, String password);

	User reValidateUser(String userName, String email);

	List<Integer> getAllCategory();

	boolean updatePassword(String email, String uName, String password);

	boolean registerUser(String uname, String password, String email, String role);

	List<Product> getProducts(int cid);

}
