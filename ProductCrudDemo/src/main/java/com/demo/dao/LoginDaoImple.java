package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.demo.bean.User;

public class LoginDaoImple implements LoginDao{
	
	static Connection conn = null;
	static PreparedStatement  validUser=null;
	static {
		conn = DBUtil.getConnection();
		try {
			validUser = conn.prepareStatement("select * from user where userName=? and password = ?");
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public User checkUser(String userName, String password) {
		try {
			validUser.setString(1, userName);
			validUser.setString(2, password);
			ResultSet  rs = validUser.executeQuery();
			if(rs.next())
			{
				// uId | userName | password | email           | role
				return new User(rs.getString(2),rs.getString(4),rs.getString(5));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
}
