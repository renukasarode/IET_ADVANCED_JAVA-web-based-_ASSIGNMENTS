package com.demo.test;

import java.time.LocalDate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.NonPerishableProduct;
import com.demo.beans.PerishableProduct;
import com.demo.beans.Product;

public class TestProduct {

	public static void main(String[] args) {
      SessionFactory sf = new Configuration().configure().buildSessionFactory();
      Session session = sf.openSession();
      Transaction tr = session.beginTransaction();
      
      Product p1 = new PerishableProduct(1,"tea",12,120,LocalDate.of(2001, 12, 5),LocalDate.of(2002, 4, 4));
      Product p2 = new NonPerishableProduct(2,"penHolder",4,1000,LocalDate.of(2001, 12, 5),6);
      
      session.save(p1);
      session.save(p2);
      
      tr.commit();
      session.close();
      sf.close();
      
	}

}
