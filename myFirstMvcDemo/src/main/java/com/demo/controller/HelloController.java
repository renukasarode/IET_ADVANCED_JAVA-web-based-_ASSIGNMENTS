package com.demo.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

public class HelloController {
	
	@GetMapping("/hello")
	public String sayHello() {
		return "hello"; 
		
	}
	@GetMapping("/welcome")
	public ModelAndView sayWelcome() {
		String msg = "welcome msg from controller";
		return new ModelAndView("welcome","message",msg);
	}
	
	@GetMapping("/test")
	public String testdata(Model mymodel) {
		mymodel.addAttribute("name","sarvesh");
		mymodel.addAttribute("email","sarvesh@123");
		return "testdata";
	}
}
