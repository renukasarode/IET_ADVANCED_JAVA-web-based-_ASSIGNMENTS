package com.demo.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.Employee;

public class TestEmployee {

	public static void main(String[] args) {
       SessionFactory sf = new Configuration().configure().buildSessionFactory();
       Session session = sf.openSession();
       Transaction tr = session.beginTransaction();
       Employee e = new Employee(1,"rtrt",45000,"It",34);
       Employee e1 = new Employee(2,"rtrt",45000,"It",34);
       session.save(e);
       session.save(e1);
       
       tr.commit();
       session.close();
       sf.close();
	}

}
