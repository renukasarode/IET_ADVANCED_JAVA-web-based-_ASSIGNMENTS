package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.demo.beans.Product;

public class ProductDaoImple implements ProductDao {
	
	static Connection conn = null;
	static PreparedStatement prepInsert =null;
	static PreparedStatement prepFindByID =null;
	static PreparedStatement prepDeleteByID =null;
	static PreparedStatement prepUpdateByID =null;
	static PreparedStatement prepDisplayAll =null;
	static PreparedStatement prepDisplayAllSorted =null;
	
	
	static {
		conn = DBUtilConnection.getMyConnection();
		try {
			 prepInsert = conn.prepareStatement("INSERT INTO PRODUCT1 VALUES(?,?,?,?,?)");
			 prepFindByID = conn.prepareStatement("SELECT * FROM PRODUCT1 WHERE ID=?");
			 prepDeleteByID = conn.prepareStatement("DELETE FROM PRODUCT1 WHERE ID=?");
			 prepUpdateByID = conn.prepareStatement("UPDATE PRODUCT1 SET quantity=?,price=? WHERE ID = ?");
			 prepDisplayAll = conn.prepareStatement("SELECT * FROM PRODUCT1");
			 prepDisplayAllSorted = conn.prepareStatement("SELECT * FROM PRODUCT1 ORDER BY PRICE");
			 
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public boolean saveProduct(Product p) {
		try {
			prepInsert.setInt(1, p.getPid());
			prepInsert.setString(2, p.getpName());
			prepInsert.setInt(3, p.getQnt());
			prepInsert.setDouble(4, p.getPrice());
			prepInsert.setDate(5,java.sql.Date.valueOf(p.getDate()));
			
			int n = prepInsert.executeUpdate();
			if(n>0)
				return true;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean searchById(int id) {
		try {
			prepFindByID.setInt(1, id);
			ResultSet rs =prepFindByID.executeQuery();
			if(rs.next())
			{
				return true;
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean deleteProduct(int id) {
//		boolean status = searchById(id);
		try {
			prepDeleteByID.setInt(1, id);
			int n =prepDeleteByID.executeUpdate();
			if(n>0)
				return true;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return false;
	}

	@Override
	public boolean updateById(int id, double price, int qty) {
		try {
			prepUpdateByID.setInt(1, qty);
			prepUpdateByID.setDouble(2, price);
			prepUpdateByID.setInt(3, id);
			int n =prepUpdateByID.executeUpdate();
			if(n>0)
			{
				return true;
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public List<Product> findAll() {
		List<Product> pList = new ArrayList<>();
		try {
			ResultSet rs = prepDisplayAll.executeQuery();
			while(rs.next())
			{
				pList.add(new Product(rs.getInt(1),rs.getString(2),rs.getInt(3),rs.getDouble(4),rs.getDate(5).toLocalDate()));
			}
			return pList;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<Product> findAllSorted() {
		List<Product> pList = new ArrayList<>();
		try {
			ResultSet rs = prepDisplayAllSorted.executeQuery();
			while(rs.next())
			{
				pList.add(new Product(rs.getInt(1),rs.getString(2),rs.getInt(3),rs.getDouble(4),rs.getDate(5).toLocalDate()));
			}
			return pList;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
}
