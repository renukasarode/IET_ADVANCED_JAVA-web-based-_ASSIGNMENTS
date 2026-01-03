package com.demo.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.MyUser;
import com.demo.beans.Product;


public class TestMyUser {

	public static void main(String[] args) {
		SessionFactory sf=new Configuration().configure().buildSessionFactory();
		Product p1 = new Product("pen",12,34);
		Product p2= new Product("pencil",23,43);
		
		MyUser u1 = new MyUser(101,"test","test@123");
		MyUser u2 = new MyUser(102,"test1","test1@123");
		
		Session session=sf.openSession();
		Transaction tr=session.beginTransaction();
		
		
		
		
		session.save(u1);
		session.save(u2);
		session.save(p1);
		session.save(p2);
		tr.commit();
		session.close();
		sf.close();
	}

}
