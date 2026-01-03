package com.demo.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.demo.beans.Product;
import com.demo.beans.User;
import com.demo.service.ProductService;

@Controller
@RequestMapping("/product")
public class ProductController {
	
	@Autowired
	ProductService pSer;
	
	@GetMapping("/showproduct")
	public ModelAndView getAllProducts(HttpSession session)
	{
	User user  = (User) session.getAttribute("user");
	if(user!=null && user.getRole().equals("user"))
	{
		List<Product> pList = pSer.getAllProducts();
		return new ModelAndView("showproduct","pList",pList);
	}
	else
	{
		return new ModelAndView("loginpage","message","please provide the valid credentials");
	}
	
	}
	
	public String showProductForm(Model m)
	{
		m.addAttribute(new Product());
		return "insertProduct";
	}
	
	public ModelAndView insertProduct(@ModelAttribute Product p)
	{
		System.out.println(p);
		boolean status = pSer.addProduct(p);
		return new ModelAndView("redirect:/product/showproduct");
	}
}
