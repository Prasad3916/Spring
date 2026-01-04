package com.example.servlet;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/Factorial")
public class Factorial extends GenericServlet {
	private static final long serialVersionUID = 1L;
       

	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		
		
		PrintWriter writer = response.getWriter();
		

		
		String num1 = request.getParameter("number1");
		String num2 = request.getParameter("number2");
		int res = Integer.parseInt(num1) + Integer.parseInt(num2);
		
		System.out.println(res);
		writer.println("<h1>"+res+"</h1>");
		
		
		
	}

}
