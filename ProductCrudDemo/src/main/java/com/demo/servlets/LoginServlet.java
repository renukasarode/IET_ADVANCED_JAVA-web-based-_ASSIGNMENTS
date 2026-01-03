package com.demo.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.bean.User;
import com.demo.service.LoginService;
import com.demo.service.LoginServiceImple;


public class LoginServlet extends HttpServlet{
	public void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException, ServletException {
	 res.setContentType("text/html");
	 PrintWriter out = res.getWriter();
	 String userName = req.getParameter("user");
	 String password = req.getParameter("password");
	 LoginService ser = new LoginServiceImple();
	 User u = ser.validateUser(userName,password);
	 if(u!=null)
	 {
//		 out.println("<h2>valid user</h2>");
		 RequestDispatcher rd = req.getRequestDispatcher("showproduct");
		 rd.forward(req, res);
	 }
	 else
	 {
		 out.println("<h2>Invalid user</h2>");
		 RequestDispatcher rd = req.getRequestDispatcher("login.html");
		 rd.include(req, res);
		 
	 }
	 
		
	}
}
