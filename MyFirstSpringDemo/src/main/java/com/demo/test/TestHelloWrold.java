package com.demo.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.demo.bean.Employee;
import com.demo.bean.HelloWorld;
import com.demo.bean.MyUser;



public class TestHelloWrold {

	public static void main(String[] args) {
		ApplicationContext ctx = new ClassPathXmlApplicationContext("springconfig.xml");
		HelloWorld hwbean = (HelloWorld) ctx.getBean("hw");
		String msg = hwbean.sayHello();
		System.out.println(msg);
//		Employee e =new Employee(11,"sarvesh",50000);
//		 System.out.println(e);
		 Employee e = (Employee) ctx.getBean("emp1");
		 System.out.println(e);
		 
		 MyUser u1 = (MyUser) ctx.getBean("u1");
		 System.out.println(u1);
		 
		 
		((ClassPathXmlApplicationContext) ctx).close();
	
		
		
}

}
