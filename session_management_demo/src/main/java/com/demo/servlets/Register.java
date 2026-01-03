package com.demo.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.service.ProductService;
import com.demo.service.ProductServiceImple;


@WebServlet("/registerservlet")
public class Register extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		String uname = request.getParameter("uname");
		String password = request.getParameter("pass");
		String email = request.getParameter("email");
		String role = request.getParameter("role");
		
		ProductService pSer = new ProductServiceImple();
		boolean status = pSer.registerUser(uname,password,email,role);
		if(status)
		{
			out.println("register success");	
			RequestDispatcher rd = request.getRequestDispatcher("login.html");
			rd.include(request, response);
			}
		else
		{
			out.println("not register");
			RequestDispatcher rd = request.getRequestDispatcher("regiter.html");
			rd.include(request, response);
		}
	}
}
