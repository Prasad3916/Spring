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
@WebServlet("/UpdateUser")
public class UpdateUser extends GenericServlet {
	private static final long serialVersionUID = 1L;
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		String column = request.getParameter("column");
		String id=request.getParameter("id");
		String fieldvalue=request.getParameter("field");
		System.out.println(column);
		System.out.println(id);
		PrintWriter writer = response.getWriter();
		String query="update registerform set "+column +"= ? where id = ?";
		System.out.println(query);
		int executeUpdate=0;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydata","root","Prasad");
			PreparedStatement statement = connection.prepareStatement(query);
			statement.setString(1, fieldvalue);
			statement.setString(2, id);
			 executeUpdate = statement.executeUpdate();
			 writer.println("<h1>"+executeUpdate+" Rows Updated</h1>");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		writer.println("<a href='http://localhost:8080/CrudOperations/'>Go Back</a>");

	}

}
