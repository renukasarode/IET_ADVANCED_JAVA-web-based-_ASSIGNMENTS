package com.demo.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.catalina.connector.Response;

import com.demo.bean.Product;
import com.demo.service.AddProductService;
import com.demo.service.AddProductServiceImple;

public class ShowProduct extends HttpServlet{
	public void doPost(HttpServletRequest req,HttpServletResponse resp) throws IOException {
		resp.setContentType("text/html");
		
		PrintWriter out  = resp.getWriter();
		AddProductService pServ = new AddProductServiceImple();
		List<Product> pList = pServ.getAllProducts();
		out.println("<table border ='2 px'><tr>");
		out.println("<td>Id</td><td>ProductName</td><td>Quantity</td><td>Price</td><td>ExpDate</td><td>Cid</td><td>Action</td></tr>");
		if(pList!=null && !pList.isEmpty())
		{
	    for(Product p: pList)
	    {
	    	out.println("<tr><td>"+p.getPid()+"</td><td>"+p.getEname()+"</td><td>"+p.getQty()+"</td><td>"+p.getPrice()+"</td><td>"+p.getExpdate()+"</td><td>"+p.getCid()+"</td>"
	    			+ "<td><a href='editproduct?pid="+p.getPid()+"'>Edit</a>"+" / "+
	    			"<a href='deleteproduct?pid="+p.getPid()+"'>delete</a></td></tr>");
	    }
		}
		out.println("</table>");
		out.println("<a href='addproduct.html'>Add new product</a>");
	}
	public void doGet(HttpServletRequest req,HttpServletResponse resp) throws IOException {
		doPost(req,resp);
	}

}
