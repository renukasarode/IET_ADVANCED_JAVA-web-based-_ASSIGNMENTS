package com.demo.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
static Connection conn=null;
public static Connection getConnection() {
	try {
		if(conn==null)
		{
			 DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
			  String url = "jdbc:mysql://192.168.10.117:3306/dac78?useSSL=false";
			 conn =  DriverManager.getConnection(url,"dac78","welcome");
		}
		return conn;
		
	} catch (SQLException e) {
		e.printStackTrace();
	}
	return null;
}
}


