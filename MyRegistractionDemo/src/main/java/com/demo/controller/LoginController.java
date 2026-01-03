package com.demo.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.demo.beans.User;
import com.demo.service.loginService;

@Controller
@RequestMapping("/login")
public class LoginController {
	@Autowired
	loginService lSer;
	
	
	@GetMapping("/loginuser")
	public String showLoginForm()
	{
		return "loginpage";
	}
	
	@PostMapping("/validateuser")
	public ModelAndView validateUser(HttpSession session,@RequestParam("user") String uname,@RequestParam("pass") String password )
	{
		User user = lSer.validateUser(uname,password);
//		System.out.println("user"+user);
		if(user!=null)
		{
			session.setAttribute("user", user);
//			return new ModelAndView("loginpage","message","valid credentials");
			return new ModelAndView("redirect:/product/showproduct");
			//System.out.println("user data "+user);
		}
		else
		{
			return new ModelAndView("loginpage","message","invalid credentials");
		}
		
	}
	
	public String showRegisterForm(Model m)
	{
//		m.addAllAttributes("register",new RegistrationForm());
		return null;
		
	}

}
