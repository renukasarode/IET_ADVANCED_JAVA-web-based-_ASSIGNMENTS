package com.demo.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.service.AddProductService;
import com.demo.service.AddProductServiceImple;

public class DeleteProduct extends HttpServlet {
	public void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException, ServletException {
		res.setContentType("text/html");
		PrintWriter out = res.getWriter();
		AddProductService pSer = new AddProductServiceImple();
		int id= Integer.parseInt(req.getParameter("pid"));
		boolean status = pSer.deleteProductById(id);
		RequestDispatcher rd= req.getRequestDispatcher("showproduct");
		rd.forward(req, res);
		
		
		
	}

}
