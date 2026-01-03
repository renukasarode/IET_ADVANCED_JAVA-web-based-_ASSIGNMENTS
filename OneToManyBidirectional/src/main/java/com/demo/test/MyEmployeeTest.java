package com.demo.test;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.Department;
import com.demo.beans.Employee;


public class MyEmployeeTest {

	public static void main(String[] args) {
      SessionFactory sf = new Configuration().configure().buildSessionFactory();
      Session session = sf.openSession();
      Transaction tr = session.beginTransaction();
      Department d1 = new Department(101,"it","pune");
      Department d2 = new Department(102,"gaming","pune");
      
      Employee e1 = new Employee(1,"emp1",LocalDate.of(2020, 5, 7),2000,d1);
      Employee e2 = new Employee(2,"emp2",LocalDate.of(2023, 6, 8),2000,d1);
      Employee e3 = new Employee(3,"emp3",LocalDate.of(2020, 3, 7),2000,d2);
      Employee e4 = new Employee(4,"emp4",LocalDate.of(2020, 2, 3),2000,d2);
      
      Set<Employee> eset1 = new HashSet();
      eset1.add(e1);
      eset1.add(e2);
      
      Set<Employee> eset2 = new HashSet();
      eset1.add(e3);
      eset1.add(e4);
      
      d1.seteSet(eset1);
      d2.seteSet(eset2);
      
      session.save(d1);
      session.save(d2);
      session.save(e1);
      session.save(e2);
      session.save(e3);
      session.save(e4);
      
      tr.commit();
      session.close();
      sf.close();
	}
}
