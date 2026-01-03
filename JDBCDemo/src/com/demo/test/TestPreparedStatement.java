package com.demo.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLData;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Year;

public class TestPreparedStatement {
	public static void main(String[] args) {
	 Connection conn=null;
	 
	 try {
		 DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
		 String url = "jdbc:mysql://192.168.10.117:3306/dac78?useSSL=false";
		conn= DriverManager.getConnection(url,"dac78","welcome");
		 PreparedStatement prepState = conn.prepareStatement("select * from stocks");
		 ResultSet rs = prepState.executeQuery();
		 while(rs.next())
		 {
			 System.out.println("day is "+rs.getInt(1));
			 System.out.println("companyName is "+rs.getString(2));
			 System.out.println("stockPrice is "+rs.getDouble(3));
			 System.out.println("since DATE is "+rs.getDate(4));
		 }
		 
		 PreparedStatement prep1 = conn.prepareStatement("insert into stocks values(?,?,?,?)");
		 
		 int day = 31;
		 String comName = "abc";
		 double price = 22222.445;
		 
		 String date = "12/3/2025";
		 LocalDate forDate  = LocalDate.now();
		 String ldt = forDate.toString();
		 int currentYear = java.time.Year.now().getValue();
		 
		 prep1.setInt(1, day);
		 prep1.setString(2, comName);
		 prep1.setDouble(3, price);
//		 prep1.setDate(4, null);
		 prep1.setInt(4,currentYear);
		 
		int n=  prep1.executeUpdate();
		if(n>0)
		{
			System.out.println("added successfully");
		}
		else
		{
			System.out.println("not added");
		}
		
		conn.prepareStatement("update table ");
		 
		 
	 }
	 catch(SQLException e)
	 {
		 e.getMessage();
		 e.printStackTrace();
	 }
	 finally {
		 try {
			 conn.close();
		 }
		 catch(SQLException e)
		 {
			 e.getMessage();
			 e.printStackTrace();
		 }
	 }
	 
	}

}
