package com.example;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
@WebServlet("/UserNameValidation")
public class UserNameValidation extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			String firstName = request.getParameter("firstname");
			PrintWriter writer = response.getWriter();
			RequestDispatcher requestDispatcher =null;
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydata","root","Prasad");
				PreparedStatement statement = connection.prepareStatement("select * from registerform where firstname=? limit 1");
				statement.setString(1, firstName);
				ResultSet resultSet = statement.executeQuery();
				HttpSession session = request.getSession();
				session.setMaxInactiveInterval(10);
				if(resultSet.next()) {
					requestDispatcher= request.getRequestDispatcher("password.html");
					requestDispatcher.include(request, response);
					session.setAttribute("name", resultSet.getString(3));
				} 
				else {
					requestDispatcher = request.getRequestDispatcher("index.html");
					requestDispatcher.include(request, response);
					writer.println("<h1>Enter Valid User</h1>");
				}
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			} catch (SQLException e) {
				e.printStackTrace();
			}
	}
}
