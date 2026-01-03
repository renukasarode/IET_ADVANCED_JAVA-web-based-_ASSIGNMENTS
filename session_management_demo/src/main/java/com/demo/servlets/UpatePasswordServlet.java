package com.demo.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.demo.service.ProductService;
import com.demo.service.ProductServiceImple;


@WebServlet("/UpatePasswordServlet")
public class UpatePasswordServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	 response.setContentType("text/html");
	 PrintWriter out = response.getWriter();
	 HttpSession session = request.getSession();
	String email =  (String) session.getAttribute("email");
	String uName = (String) session.getAttribute("uname");
	String password = request.getParameter("cpass");
	
	ProductService pSer = new ProductServiceImple();
//	out.println("email"+email);
//	out.println("uName"+uName);
//	out.println("password"+password);
	boolean status = pSer.updatePassword(email,uName,password);
	if(status)
	{
		out.println("updated successfully");
		RequestDispatcher rd = request.getRequestDispatcher("login.html");
		rd.include(request, response);
	}
	else
	{
		out.println("not updated");
		RequestDispatcher rd = request.getRequestDispatcher("validate");
		rd.forward(request, response);
	}
	}

}
