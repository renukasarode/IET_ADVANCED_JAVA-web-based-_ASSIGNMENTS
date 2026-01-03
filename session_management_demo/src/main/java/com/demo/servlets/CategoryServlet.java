package com.demo.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.security.auth.message.callback.PrivateKeyCallback.Request;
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

@WebServlet("/category")
public class CategoryServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
     
	public  void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		HttpSession session= request.getSession();
		User user =(User) session.getAttribute("user");
//		out.println("user "+user);
		if(user!=null && user.getRole().equals("user"))
		{
			ProductService pSer =  new ProductServiceImple();
			List<Integer> cList = pSer.getAllCategory();
			out.println("<form action='ProductServlet' method='post'><select name='category'>");
			for(int i :cList) {
				out.println("<option value='"+i+"'>"+i+"</option><br>");
			}
			out.println("</select><button type='submit' id='btn' name='btn'>show products</button></form>");
		}
		else
		{
			out.println("invalid access");
			RequestDispatcher rd = request.getRequestDispatcher("login.html");
			rd.include(request, response);
		}
	}
}
