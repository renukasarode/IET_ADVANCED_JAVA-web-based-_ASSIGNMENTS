package com.demo.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.bean.Product;
import com.demo.service.AddProductService;
import com.demo.service.AddProductServiceImple;

public class UpdateProduct extends HttpServlet {
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException
	{
	  res.setContentType("text/html");
	  PrintWriter out = res.getWriter();
	  int pid = Integer.parseInt(req.getParameter("pid"));
		String pName = req.getParameter("pname");
		int qnt = Integer.parseInt(req.getParameter("qty"));
		double price = Double.parseDouble(req.getParameter("price"));
		String expdate = req.getParameter("pdate");
		LocalDate ldt = LocalDate.parse(expdate,DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		int cid = Integer.parseInt(req.getParameter("cid"));
		
		Product pObj = new Product(pid,pName,qnt,price,ldt,cid);
		AddProductService pSer = new AddProductServiceImple();
		boolean status = pSer.updateProduct(pObj);
		RequestDispatcher rd = req.getRequestDispatcher("showproduct");
		rd.forward(req, res);
	  
	}

}
