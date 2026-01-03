package com.demo.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import javax.security.auth.message.callback.PrivateKeyCallback.Request;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.jasper.tagplugins.jstl.core.Out;

import com.demo.bean.Product;
import com.demo.service.AddProductService;
import com.demo.service.AddProductServiceImple;

public class AddProductServlet extends HttpServlet {
	public void doPost(HttpServletRequest req , HttpServletResponse resp) throws ServletException, IOException
	{
		
		int pid = Integer.parseInt(req.getParameter("id"));
		String pName = req.getParameter("pname");
		int qnt = Integer.parseInt(req.getParameter("qty"));
		double price = Double.parseDouble(req.getParameter("price"));
		String expdate = req.getParameter("expDate");
		LocalDate ldt = LocalDate.parse(expdate,DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		int cid = Integer.parseInt(req.getParameter("cid"));
		
		Product pObj = new Product(pid,pName,qnt,price,ldt,cid);
		
		
		AddProductService aSer = new AddProductServiceImple();
		boolean status = aSer.addProduct(pObj);
		RequestDispatcher rd = req.getRequestDispatcher("showproduct");
		rd.forward(req, resp);
		
		//display in form 
	
		
		
		
		
		
		
		
	}
}


