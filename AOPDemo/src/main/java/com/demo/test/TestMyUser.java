package com.demo.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.demo.aop.MyAdvices;
import com.demo.beans.MyUser;

public class TestMyUser {
	public static void main(String[] args) {
		ApplicationContext ctx = new ClassPathXmlApplicationContext("springconfig.xml");
		MyUser u1 = (MyUser) ctx.getBean("myUser");
		System.out.println(u1);
		u1.m1();
		int ans  = u1.m2(21);
		System.out.println("ans" + ans);
		
		System.out.println(u1.getName());
		
		
		
		
		
	}
}
