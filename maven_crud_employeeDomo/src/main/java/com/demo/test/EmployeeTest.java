package com.demo.test;

import java.util.List;
import java.util.Scanner;

import com.demo.beans.Employee;
import com.demo.service.EmployeeService;
import com.demo.service.EmployeeServiceImple;
import com.demo.service.ProjectService;
import com.demo.service.ProjectServiceImple;

public class EmployeeTest {

	public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
       EmployeeService eSer = new EmployeeServiceImple();
       ProjectService Pser = new ProjectServiceImple();
       int choice=0;
       do {
			System.out.println("1. Add project");
			System.out.println("2. Add Employees");
		    System.out.println("3. show all employees");
		    System.out.println("4. delete employee");
			System.out.println("5. update Employees salary");
			System.out.println("6. Add employee in existing project");
			System.out.println("7. display employee in sorted order");
		    System.out.println("8. exit\nchoice:");
		    
		    choice=sc.nextInt();
		    
		    switch(choice) {
		    case 1:{
		    	Pser.addNewProject();
		    	break;
		    }
		    case 2:{
		    	boolean status=eSer.addNewEmployee();
		    	if(status) {
		    		System.out.println("employee added successfully");
		    	}else {
		    		System.out.println("Not added");
		    	}
		    	break;
		    }
		    case 3:{
		    	List<Employee> elist=eSer.getAllEmployee();
		    	elist.stream().forEach(System.out::println);
		    	break;
		    }
		    case 4:{
		    	System.out.println("eneter employeeid to delete");
		    	int empid=sc.nextInt();
		    	boolean status=eSer.deleteById(empid);
		    	if(status) {
		    		System.out.println("employee deleted successfully");
		    	}else {
		    		System.out.println("Not deleted");
		    	}
		    	break;
		    }
		    case 5:{
		    	System.out.println("eneter employeeid to update");
		    	int empid=sc.nextInt();
		    	System.out.println("enetr new salary");
		    	double sal=sc.nextDouble();
		    	System.out.println("enetr new name");
		    	String name=sc.next();
		    	boolean status=eSer.updateEmployeeById(empid,name,sal);
		    	if(status) {
		    		System.out.println("employee updated successfully");
		    	}else {
		    		System.out.println("Not updated");
		    	}
		    	break;
		    }
		    case 6:{
		    	System.out.println("enter employeeid for adding project");
		    	int eid=sc.nextInt();
		    	System.out.println("enter project id to add");
		    	int pid=sc.nextInt();
		    	boolean status=eSer.addProjectToEmployee(eid,pid);
		    	if(status) {
		    		System.out.println("employee updated successfully with project addition");
		    	}else {
		    		System.out.println("Not updated");
		    	}
		    	break;
		    }
		     case 7:{
		    	 List<Employee> elist=eSer.SortEmployeeBySalary();
			    	elist.stream().forEach(System.out::println);
			    	break;
			    	
		     }
		    case 8:{
		    	sc.close();
		    	eSer.closeMySessionFactory();
		    	System.out.println("Thank you for visiting .......");
		    }
		    default:{
		    	System.out.println("You have entered wrong choice");
		    }
		    }
		    
		}while(choice!=8);
	}

}
