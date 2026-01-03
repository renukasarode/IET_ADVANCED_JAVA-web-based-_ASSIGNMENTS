package com.demo.test;

import java.sql.Connection;
import java.sql.DriverManager;

public class TestCreateStatement {

	public static void main(String[] args) {
		
		DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());

	}

}
