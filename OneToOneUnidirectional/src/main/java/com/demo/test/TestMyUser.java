package com.demo.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.Address;
import com.demo.beans.User;

public class TestMyUser {

	public static void main(String[] args) {
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session = sf.openSession();
		Transaction tr = session.beginTransaction();
		Address a1 = new Address("pune","mahalaxmi","1233433");
		Address a2 = new Address("pune","s.b.road","23445454");
		
		User u1 = new User("radha","12323232322",a1);
		User u2 = new User("r1","232323232",a1);
		User u3 = new User("rrt","23343434",a2);
		
		session.save(a1);
		session.save(a2);
		
		session.save(u1);
		session.save(u2);
		session.save(u3);
		
		tr.commit();
		session.close();
		sf.close();
		

	}

}
