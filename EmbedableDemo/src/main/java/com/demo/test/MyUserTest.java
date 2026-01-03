package com.demo.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.Address;
import com.demo.beans.User;


public class MyUserTest {

	public static void main(String[] args) {
		
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
//		Session session = sf.openSession();
//		Transaction tr = session.beginTransaction();
//		
//		Address a1 = new Address(101,"pune","mahalaxmi","1233433");
//		Address a2 = new Address(102,"pune","s.b.road","23445454");
//		
//		User u1 = new User(1,"radha","12323232322",a1);
//		User u2 = new User(2,"r1","232323232",a1);
//		User u3 = new User(3,"rrt","23343434",a2);
//		
//		session.save(u1);
//		session.save(u2);
//		session.save(u3);
		Session session= sf.openSession();
		Transaction tr = session.beginTransaction();
		System.out.println("before get");
//		User u = session.get(User.class, 1);  // /eager fetch
		User u1 = session.load(User.class, 1); // /lazy fetch
		
		System.out.println("after get");
		System.out.println(u1);
		tr.commit();
		session.close();
		sf.close();
		

	}

}
