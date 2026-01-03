package com.demo.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.demo.beans.Product;

@Repository
public class ProductDaoImple implements ProductDao{
	
	@Autowired
	JdbcTemplate jdbcTemp;

	@Override
	public List<Product> getAllProducts() {
		List<Product> pList = jdbcTemp.query("select * from product1", (rs,numrows)->{
			Product p = new Product();
			p.setPid(rs.getInt(1));
			p.setPname(rs.getString(2));
			p.setQnt(rs.getInt(3));
			p.setPrice(rs.getDouble(4));
			p.setCid(rs.getInt(5));
			
			if(rs.getDate(6)!=null)
			{
			p.setMfg(rs.getDate(6).toLocalDate());
			}
			else
			{
			 p.setMfg(null);
			}
			
			return p;
		});
		return pList;
	}

	@Override
	public boolean addProduct(Product p) {
		int n =jdbcTemp.update("INSERT INTO PRODUCT1 VALUES()", new Object[] {p.getPid(),p.getPname(),p.getQnt(),p.getPrice(),p.getMfg(),p.getCid()});
		return n>0;
	}

}
