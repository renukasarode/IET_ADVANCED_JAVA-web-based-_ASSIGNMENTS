package com.demo.service;

import com.demo.bean.User;
import com.demo.dao.LoginDao;
import com.demo.dao.LoginDaoImple;

public class LoginServiceImple implements LoginService {
	LoginDao lDao = null;
	
	public LoginServiceImple()
	{
		lDao = new LoginDaoImple();
	}

	@Override
	public User validateUser(String userName,String password) {
		return lDao.checkUser(userName,password);
	}

}
