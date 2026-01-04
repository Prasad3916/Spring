package com.example.servlet;
import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/IsEvenOrOdd")
public class IsEvenOrOdd extends GenericServlet {
	private static final long serialVersionUID = 1L;

	String name="Pambi Bhavani Prasad";
	int age=21;
	String address="Hyderabad";
	

	@Override
	public String toString() {
		return "IsEvenOrOdd [name=" + name + ", age=" + age + ", address=" + address + "]";
	}


	@Override
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		
		String result =request.getParameter("number");
		
		PrintWriter writer = response.getWriter(); 
		try {
			 
			int  number=Integer.parseInt(result);
				if(number%2==0) { 
					writer.println("<h1> "+ number+" Is Even Number</h1>");

				}
				else {
					writer.println("<h1> "+ number+" Is Odd Number</h1>");
				
				}
				writer.println("<a href=\"http://localhost:8080/WebProject/\">Go Back</a>\r\n"
						+ "");
		}
		catch(Exception e) {
			writer.println("<h1>"+e.getMessage()+"</h1>");
		}

		
		
		
	}

}
