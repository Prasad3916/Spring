<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body> 
	<%
		String userid=request.getParameter("userid");
		String query="select * from registerform where id=?";
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/mydata","root","Prasad");
		PreparedStatement pstmt=con.prepareStatement(query);
		pstmt.setString(1,userid);
		ResultSet res=pstmt.executeQuery();
		if(res.next()){
			%>
			<h1> ID :  <%= res.getString(1) %></h1>
			<h1> FirstName :  <%= res.getString(2) %></h1>
			<h1>LastName :  <%= res.getString(3) %></h1>
			<h1> Contact :  <%= res.getString(4) %></h1>
			<h1> Password :  <%= res.getString(5) %></h1>
			<%
		}
		else{
		%>
		<h1>Invalid User</h1>
		<%} %>
	
</body>
</html>