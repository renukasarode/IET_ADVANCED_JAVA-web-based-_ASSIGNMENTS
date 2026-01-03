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
      Product p1 = new PerishableProduct(1,"choco",12,121,LocalDate.of(2001, 5, 4),LocalDate.of(2003, 3, 7));
      Product p2 = new NonPerishableProduct(2,"pen",12,121,LocalDate.of(2001, 5, 4),67);
      
      session.save(p1);
      session.save(p2);
      tr.commit();
      session.close();
      sf.close();
      
	}

}
