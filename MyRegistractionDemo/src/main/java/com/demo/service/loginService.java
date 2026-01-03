package com.demo.service;

import com.demo.beans.User;

public interface loginService {

	User validateUser(String uname, String password);

}
