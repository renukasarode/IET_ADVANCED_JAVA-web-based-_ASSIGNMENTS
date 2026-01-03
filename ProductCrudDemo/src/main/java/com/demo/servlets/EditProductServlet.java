package com.demo.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.format.DateTimeFormatter;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.bean.Product;
import com.demo.service.AddProductService;
import com.demo.service.AddProductServiceImple;

public class EditProductServlet extends HttpServlet{
	public void doGet(HttpServletRequest req,HttpServletResponse resp) throws IOException{
		resp.setContentType("text/html");
		PrintWriter out= resp.getWriter();
		int pid = Integer.parseInt(req.getParameter("pid"));
//		out.println("pid"+pid);
		AddProductService pSer= new AddProductServiceImple();
		Product p = pSer.getProductById(pid);
		out.println("<form action='updateproduct' method ='post'>");
		out.println(" PID : <input type ='text' name ='pid'  value = '"+p.getPid()+"'readonly><br>");
		out.println(" PRODUCTNAME : <input type ='text' name ='pname'  value = '"+p.getEname()+"'><br>");
		out.println(" PRODUCT QTY : <input type ='text' name ='qty'  value = '"+p.getQty()+"'><br>");
		out.println(" PRODUCT PRICE : <input type ='text' name ='price'  value = '"+p.getPrice()+"'><br>");
		String dt = p.getExpdate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		out.println(" EXP DATE : <input type ='text' name ='pdate'  value = '"+dt+"'><br>");
		out.println(" CID : <input type ='text' name ='cid'  value = '"+p.getCid()+"'><br>");
		out.println("<button type='submit' name='btn' id='btn'>Update</button></form>");
	}
}
