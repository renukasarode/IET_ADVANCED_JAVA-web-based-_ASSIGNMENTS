package com.demo.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class TestCreateStatement {
	static Connection conn=null;

	public static void main(String[] args) throws SQLException {
		try {
			DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
		
		String url = "jdbc:mysql://192.168.10.117:3306/dac78?useSSL=false";
		try {
			conn = DriverManager.getConnection(url,"dac78","welcome");
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	 Statement st =  conn.createStatement();
	  ResultSet rs = st.executeQuery("SELECT * FROM TEAMS");
	  //display all
	  while(rs.next())
	  {
		  System.out.println("TeamsId"+ rs.getInt(1));
		  System.out.println("Members"+ rs.getString(2));
	  }
	  //update
	  int teamId = 11;
	  String members = "happy";
	  
	  String query = "insert into teams values("+teamId+",'"+members+"')";
	  System.out.println("query"+query);
	  int n= st.executeUpdate(query);
	  if(n>0)
	  {
		  System.out.println("added Successfully");
	  }
	  else
	  {
		  System.out.println("not updated");
	  }
		}
		 catch (SQLException e) {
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
