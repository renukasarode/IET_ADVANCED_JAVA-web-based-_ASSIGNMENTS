package com.demo.dao;

import com.demo.bean.User;

public interface LoginDao {

	User checkUser(String userName, String password);

}
