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
import java.sql.ResultSet;
import java.sql.SQLException;
@WebServlet("/ViewUser")
public class ViewUser extends GenericServlet {
    private static final long serialVersionUID = 1L;
    public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
        String query="select * from registerform";
        PrintWriter writer = response.getWriter();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydata","root","Prasad");

            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet executeQuery = statement.executeQuery();
            
            
            writer.println("<table border='1' cellspacing='0' cellpadding='10'>");
            writer.println("<thead style='background-color: #f2f2f2; font-weight: bold;'>");
            writer.println("<tr>");
            writer.println("<th>FirstName</th>");
            writer.println("<th>SecondName</th>");
            writer.println("<th>Phone</th>");
            writer.println("<th>Password</th>");
            writer.println("</tr>");
            writer.println("</thead>");
            writer.println("<tbody>"); 
           
            while(executeQuery.next()) {
                writer.println("<tr>");
                writer.println("<td>"+executeQuery.getString(1)+"</td>");
                writer.println("<td>"+executeQuery.getString(2)+"</td>");
                writer.println("<td>"+executeQuery.getString(3)+"</td>");
                writer.println("<td>"+executeQuery.getString(4)+"</td>");
                writer.println("</tr>");
            }
            
            writer.println("</tbody>");
            writer.println("</table>");

        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }
		writer.println("<a href='http://localhost:8080/CrudOperations/'>Go Back</a>");

    }
}