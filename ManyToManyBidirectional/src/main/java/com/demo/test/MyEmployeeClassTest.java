package com.demo.test;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.Employee;
import com.demo.beans.Project;

public class MyEmployeeClassTest {
	
 public static void main(String[] args) {
	 SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session = sf.openSession();
		Transaction tr = session.beginTransaction();
		
		Employee e1 = new Employee(101,"emp1",LocalDate.of(2001, 5, 12),56000);
		Employee e2 = new Employee(102,"emp2",LocalDate.of(2002, 6, 16),45000);
		Employee e3 = new Employee(103,"emp3",LocalDate.of(2003, 7, 16),78000);
		
		Set<Employee> eSet1 = new HashSet<>();
		eSet1.add(e1);
		eSet1.add(e2);
		eSet1.add(e3);
		
		Set<Employee> eSet2 = new HashSet<>();
		eSet1.add(e1);
		eSet1.add(e2);
		
		
	   Project p1 = new Project(1,"proj1",LocalDate.of(1001, 1, 3),eSet1);
	   Project p2 = new Project(2,"proj2",LocalDate.of(1002, 6, 3),eSet2);
	   
	   Set<Project> pSet1 = new HashSet<Project>();
	   pSet1.add(p1);
	   pSet1.add(p2);
	   
	   e1.setpSet(pSet1);
	   
	   Set<Project> pSet2 = new HashSet<>();
	   pSet2.add(p1);
	   pSet2.add(p2);
	   
	   Set<Project> pSet3 = new HashSet<>();
	   pSet3.add(p1);
	  
	
	   e2.setpSet(pSet2);
	   e1.setpSet(pSet3);
	   
	   session.save(p1);
	   session.save(p2);
		
		tr.commit();
		session.close();
		sf.close();
}	
}
