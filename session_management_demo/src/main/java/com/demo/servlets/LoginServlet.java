package com.demo.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Set;

import javax.security.auth.message.callback.PrivateKeyCallback.Request;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.catalina.connector.Response;

import com.demo.beans.User;
import com.demo.service.ProductService;
import com.demo.service.ProductServiceImple;

@WebServlet("/loginservlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		String userName = request.getParameter("uname");
		String password = request.getParameter("pass");
//		out.println("userName"+ userName);
//		out.println("password"+ password);
		ProductService pSer = new ProductServiceImple();
		User user = pSer.validateUser(userName,password);
//		out.println("valid user");
//		out.println("user"+user);
		if(user!=null)
		{
			HttpSession session = request.getSession();
			if(session.isNew())
			{
				out.println("valid user");
				out.println("new session");
				session.setMaxInactiveInterval(20000);
			}
			session.setAttribute("user", user);
			RequestDispatcher rd = request.getRequestDispatcher("category");
			rd.forward(request, response);
		}
		else
		{
		out.println("invalid user");
		RequestDispatcher rd = request.getRequestDispatcher("login.html");
		rd.include(request, response);
		}
	}
}
