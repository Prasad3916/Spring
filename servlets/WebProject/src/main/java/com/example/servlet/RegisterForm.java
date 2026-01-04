package com.example.servlet;
import jakarta.servlet.GenericServlet;



import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
@WebServlet("/RegisterForm")
public class RegisterForm extends GenericServlet {
	private static final long serialVersionUID = 1L;
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		String parameter1 = request.getParameter("firstName");
		String parameter2 = request.getParameter("lastName");
		String parameter3 = request.getParameter("phone");
		String parameter4 = request.getParameter("password");
		System.out.println(parameter1);
		System.out.println(parameter2);
		System.out.println(parameter3);
		System.out.println(parameter4);
		String query="insert into registerform values(?,?,?,?)";
		PrintWriter writer = response.getWriter();
		try {
			 Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydata","root","Prasad");
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setString(1, parameter1);
			statement.setString(2, parameter2);
			statement.setString(3, parameter3);
			statement.setString(4, parameter4);
			int executeUpdate = statement.executeUpdate();
			writer.println("<h1>"+ executeUpdate +" Rows Affected"+"</h1>");
			connection.close();
			statement.close();
		} 
		catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		catch (SQLException e) {
			e.printStackTrace();
		} 
	}
}
