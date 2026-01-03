package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.demo.bean.Product;

public class AddProductDaoImple implements AddProductDao{
	static Connection conn =null;
	static PreparedStatement addProduct =null;
	static PreparedStatement selProduct = null;
	static PreparedStatement getProductById = null;
	static PreparedStatement updateProductByID = null;
	static PreparedStatement deleteByProductId = null;
	
	static {
		conn =DBUtil.getConnection();
	    try {
	    	selProduct = conn.prepareStatement("SELECT * FROM PRODUCT1");
			addProduct =  conn.prepareStatement("INSERT INTO PRODUCT1 VALUES(?,?,?,?,?,?)");
			getProductById = conn.prepareStatement("SELECT * FROM PRODUCT1 WHERE ID=?");
			// name | quantity | price  | expdate    | cid
			updateProductByID =conn.prepareStatement("UPDATE PRODUCT1 SET NAME =? , QUANTITY = ?,PRICE = ?,EXPDATE = ?,CID = ? WHERE ID= ?");
			deleteByProductId=conn.prepareStatement("DELETE FROM PRODUCT1 WHERE ID=?");
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	
	

	@Override
	public boolean addProduct(Product pObj) {
	 try {
		 addProduct.setInt(1, pObj.getPid());
		 addProduct.setString(2, pObj.getEname());
		 addProduct.setInt(3, pObj.getQty());
		 addProduct.setDouble(4, pObj.getPrice());
		 addProduct.setDate(5, java.sql.Date.valueOf(pObj.getExpdate()));
		 addProduct.setInt(6, pObj.getCid());
		 
		 int n = addProduct.executeUpdate();
		 return n>0;
	} catch (SQLException e) {
		e.printStackTrace();
	}
		return false;
	}



	@Override
	public List<Product> getAllProduct() {
		try {
			List<Product> pList = new ArrayList<>();
			ResultSet rs = selProduct.executeQuery();
			while(rs.next())
				//id | name | quantity | price  | expdate    | cid
			{
				pList.add(new Product(rs.getInt(1),rs.getString(2),rs.getInt(3),rs.getDouble(4),rs.getDate(5).toLocalDate(),rs.getInt(6)));
			}
			return pList;
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return null;
	}



	@Override
	public Product getProductById(int pid) {
		try {
			getProductById.setInt(1, pid);
			ResultSet rs = getProductById.executeQuery();
			if(rs.next())
			{
				return new Product(rs.getInt(1),rs.getString(2),rs.getInt(3),rs.getDouble(4),rs.getDate(5).toLocalDate(),rs.getInt(6));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}



	@Override
	public boolean updateProduct(Product pObj) {
		try {
			updateProductByID.setString(1,pObj.getEname());
			updateProductByID.setInt(2,pObj.getQty());
			updateProductByID.setDouble(3,pObj.getPrice());
			updateProductByID.setDate(4,java.sql.Date.valueOf(pObj.getExpdate()));
			updateProductByID.setInt(5,pObj.getCid());
			updateProductByID.setInt(6, pObj.getPid());
			
			return updateProductByID.executeUpdate()>0;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return false;
	}



	@Override
	public boolean deleteByProductID(int id) {
		try {
			deleteByProductId.setInt(1, id);
			int n= deleteByProductId.executeUpdate();
			return n>0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
}
