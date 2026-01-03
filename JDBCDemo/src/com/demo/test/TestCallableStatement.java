package com.demo.test;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;


public class TestCallableStatement {

	public static void main(String[] args) {
		
		Connection conn=null;
		try {
		  DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
		  String url = "jdbc:mysql://192.168.10.117:3306/dac78?useSSL=false";
		 conn =  DriverManager.getConnection(url,"dac78","welcome");
		      CallableStatement call =   conn.prepareCall("call pro2(?,?)");
		      call.setInt(1, 5);
		      call.setInt(2, 7);
		      CallableStatement callStat =   conn.prepareCall("call pro3(?,?,?)");
		      callStat.setInt(1, 5);
		      callStat.setInt(2, 7);
		      
		      boolean status =  call.execute();
			     if(status)
			     {
			    	ResultSet rs =  call.getResultSet();
			    	if(rs.next())
			    	System.out.println(rs.getString(1));
			    	 System.out.println("displayed successfully");
			     }
			     else
			     {
			    	 System.out.println("failure");
			     }
		      callStat.registerOutParameter(3, java.sql.Types.INTEGER);
		     boolean status1 =  callStat.execute();
		     if(status1)
		     {
		    	 int output = callStat.getInt(3);
		    	 System.out.println("output is "+output);
		     }
		      
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		finally {
			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
		
	}

}
