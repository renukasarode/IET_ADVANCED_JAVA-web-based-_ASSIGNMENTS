package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.demo.beans.DBUtil;
import com.demo.beans.Product;
import com.demo.beans.User;

public class ProductDaoImple implements ProductDao{
	static Connection conn = null;
	static PreparedStatement validateUser;
	static PreparedStatement reValidateUser;
	static PreparedStatement selCategory;
	static PreparedStatement updatePassword;
	static PreparedStatement registerUser;
	static PreparedStatement showProductByCid;
	
	static {
		conn = DBUtil.getMyConnection();
		try {
			validateUser=conn.prepareStatement("SELECT USERNAME,EMAIL,ROLE FROM USER WHERE PASSWORD=? AND USERNAME=? ");
			reValidateUser=conn.prepareStatement("SELECT USERNAME,EMAIL,ROLE  FROM USER WHERE USERNAME=? AND EMAIL=?");
		    selCategory = conn.prepareStatement("SELECT DISTINCT CID FROM PRODUCT1");
		    updatePassword=conn.prepareStatement("UPDATE USER SET PASSWORD=? WHERE EMAIL=? AND USERNAME=?");
		    registerUser = conn.prepareStatement("INSERT INTO USER VALUES(DEFAULT,?,?,?,?)");
		    showProductByCid = conn.prepareStatement("SELECT * FROM PRODUCT1 WHERE CID=?");
		    
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	

	@Override
	public User validateUser(String userName, String password) {
		try {
			validateUser.setString(1, password);
			validateUser.setString(2, userName);
			ResultSet rs = validateUser.executeQuery();
			if(rs.next())
			{
				return new User(rs.getString(1),rs.getString(2),rs.getString(3));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}


	@Override
	public User reValidateUser(String userName, String email) {
		try {
			reValidateUser.setString(1, userName);
			reValidateUser.setString(2, email);
			ResultSet rs = reValidateUser.executeQuery();
			if(rs.next())
			{
				return new User(rs.getString(1),rs.getString(2),rs.getString(3));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}


	@Override
	public List<Integer> getAllCategory() {
		List<Integer> cList = new ArrayList<>();
		try {
			ResultSet rs = selCategory.executeQuery();
			while(rs.next())
			{
				cList.add(rs.getInt(1));
			}
			return cList;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public boolean updatePassword(String email, String uName,String password) {
		try {
			updatePassword.setString(1,password);
			updatePassword.setString(2,email);
			updatePassword.setString(3,uName);
			return updatePassword.executeUpdate()>0;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean registerUser(String uname, String password, String email, String role) {
		try {
			registerUser.setString(1, uname);
			registerUser.setString(2, password);
			registerUser.setString(3, email);
			registerUser.setString(4, role);
			return registerUser.executeUpdate()>0;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public List<Product> getProducts(int cid) {
		List<Product> pList = new ArrayList<>();
		try {
			showProductByCid.setInt(1, cid);
			ResultSet rs = showProductByCid.executeQuery();
			while(rs.next())
			{
				pList.add(new Product(rs.getInt(1),rs.getString(2),rs.getInt(3),rs.getDouble(4),rs.getDate(5).toLocalDate(),rs.getInt(6)));
			}
			return pList;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
}
