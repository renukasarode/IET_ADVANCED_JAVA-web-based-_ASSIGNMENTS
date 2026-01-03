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

import com.demo.beans.User;
import com.demo.service.ProductService;
import com.demo.service.ProductServiceImple;

@WebServlet("/validate")
public class ValidateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		String userName = request.getParameter("uname");
		String email = request.getParameter("email");
		ProductService pSer = new ProductServiceImple();
//		out.println("userName"+userName);
//		out.println("email"+email);
		User user = pSer.reValidateUser(userName,email);
//		out.println("user"+user);
		if(user!=null)
		{
			HttpSession session = request.getSession();
			session.setAttribute("email", user.getEmail());
			session.setAttribute("uname", user.getUname());
			out.println("user is valid");
			out.println("email "+user.getEmail());	
//            out.println("<form action='upatePasswordServlet'>");
//            out.println("New Password:<input type='text' id='p1' name='npass'><br>");
//            out.println("Confirm Password:<input type='text' id='p1' name='cpass'><br>");
//            out.println("<button type='submit' id='btn' name='btn'>Set Password</button>");
//            out.println("</form>");
			RequestDispatcher rd = request.getRequestDispatcher("setpassword.html");
			rd.include(request, response);
		}
		else
		{
			out.println("invalid user");	
		}
	}
}
