package com.example.servlet;
import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/ArthmeticOperation")
public class ArthmeticOperation extends GenericServlet {
	private static final long serialVersionUID = 1L;
       

	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		
		
		String num1=request.getParameter("number1");
		String num2=request.getParameter("number2");
		
		
		String op=request.getParameter("op");
		int res=0;
		switch(op) {
		case "+":
			 res=Integer.parseInt(num1)+Integer.parseInt(num2);
			 break;
		case "-":
			 res=Integer.parseInt(num1)-Integer.parseInt(num2);
			 break;
		case "*":
			 res=Integer.parseInt(num1)*Integer.parseInt(num2);
			 break;
		case "/":
			 res=Integer.parseInt(num1)/Integer.parseInt(num2);
			 break;
		case "%":
			 res=Integer.parseInt(num1)%Integer.parseInt(num2);
			 break;	
		default:
			System.out.println("Invalid");
			
		}
		
		
		PrintWriter writer = response.getWriter();
		
		writer.println("<h1>"+ res+"</h1>");
		
		
		
	}

}






