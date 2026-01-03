package com.demo.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.Product;
import com.demo.beans.User;

public class MyUserTest {

	public static void main(String[] args) {
       SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session = sf.openSession();
      Transaction tr = session.beginTransaction();
     
      User u1=new User(300,"Revati","rrrr@gmail.com");
      User u2=new User(310,"Atharva","aaa@gmail.com");
		Product p1=new Product(101,"lays22",234);
		Product p2=new Product(102,"nachos333",102);
		
		session.save(u1);
		session.save(u2);
		session.save(p1);
		session.save(p2);
      
      tr.commit();
      session.close();
      sf.close();
	}

}
