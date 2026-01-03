package com.demo.test;

import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.Employee;

public class GetTestData {
	public static void main(String[] args) {
		
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session = sf.openSession();
		Transaction tr = session.beginTransaction();
//		CriteriaBuilder cb = session.getCriteriaBuilder();
//		CriteriaQuery<Employee> cq = cb.createQuery(Employee.class);
//		Root<Employee> root  = cq.from(Employee.class);
//		cq.select(root);
//		List<Employee> eList=session.createQuery(cq).getResultList();
//		eList.stream().forEach(System.out::println);
		
		CriteriaBuilder cb = session.getCriteriaBuilder();
		CriteriaQuery cq = cb.createQuery(Employee.class);
		Root<Employee> root = cq.from(Employee.class);
		List<Employee> eList = session.createQuery(cq).getResultList();
		
		
		
		
		tr.commit();
		session.close();
		sf.close();
		
		
	}

}
