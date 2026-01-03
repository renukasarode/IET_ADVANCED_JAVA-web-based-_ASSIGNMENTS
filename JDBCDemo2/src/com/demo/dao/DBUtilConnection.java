package com.demo.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtilConnection {
	
	 static Connection conn=null;
	public static Connection getMyConnection() {
         try {
        	 if(conn==null)
        	 {
        	 DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
        	 //jdbc:mysql://192.168.10.117:3306/dac78?useSSL=false"
        	 String url = "jdbc:mysql://192.168.10.117:3306/dac78?useSSL=false";
        	 conn = DriverManager.getConnection(url,"dac78","welcome");
        	 }
         }
         catch (SQLException e) {
        	 e.printStackTrace();
		}
		return conn;
	}
	
	public static void closeConnection()
	{
		if(conn!=null)
		{
		try {
			conn.close();
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		}
	}
}
