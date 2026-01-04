package com.example.servlet;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
@WebServlet("/DeleteUser")
public class DeleteUser extends GenericServlet {
	private static final long serialVersionUID = 1L;
	@Override
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		String firstName = request.getParameter("firstName");
		PrintWriter writer = response.getWriter();
		String query="delete from registerform where firstname=?";
		int executeUpdate=0;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydata","root","Prasad");
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setString(1, firstName);
			 executeUpdate = statement.executeUpdate();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		if(executeUpdate>0) {
			writer.println("<h1>User Deleted : "+firstName+"</h1>");
		}
		else {
			writer.println("<h1>No Users Found With "+firstName+"</h1>");
		}
		
		writer.println("<a href='http://localhost:8080/CrudOperations/'>Go Back</a>");
		
	}

}
