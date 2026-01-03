package com.demo.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.beans.Product;
import com.demo.service.ProductService;
import com.demo.service.ProductServiceImple;

@WebServlet("/ProductServlet")
public class ProductServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    response.setContentType("text/html");
    PrintWriter out = response.getWriter();
    ProductService pSer = new ProductServiceImple();
    int cid = Integer.parseInt(request.getParameter("category"));
    List<Product> pList = pSer.getProducts(cid);
    if(pList!=null && !pList.isEmpty())
    {
    	out.println("<form action='addtocart' method='post'>");
    	for(Product p:pList)
    	{
    	out.println("<input type='checkbox' id="+p.getPid()+" name="+p.getPname()+" value="+p.getPname()+">");
    	out.println("<label for="+p.getPid()+">"+p.getPname()+"</label> <br>");
    	}
    	out.println("</form>");
    }
}
}
