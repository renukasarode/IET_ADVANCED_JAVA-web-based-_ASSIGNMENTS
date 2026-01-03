package com.demo.servlets;

import java.io.PrintWriter;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class CalculateServelets extends HttpServlet {
public void doGet(HttpServletRequest req, HttpServletResponse resp) {
	resp.setContentType("text/html");
	PrintWriter out  = resp.getWriter();
	
}
}
