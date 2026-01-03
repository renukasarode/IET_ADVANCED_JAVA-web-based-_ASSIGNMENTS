package com.demo.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.demo.beans.User;

@Repository
public class LoginDaoImple implements LoginDao{
	
	@Autowired
	JdbcTemplate jdbcTemp;

	public User authenticateUser(String uname, String password) {
		try {
		User user = jdbcTemp.queryForObject("SELECT *  FROM USERDATA WHERE USERNAME=? AND PASSWORD=? ",new Object[] {uname,password},BeanPropertyRowMapper.newInstance(User.class));      		
	    System.out.println("user: "+user);
	    return user;
		}
		catch(EmptyResultDataAccessException e)
		{
			System.out.println("user is empty");
			return null;
		}
	}
}
