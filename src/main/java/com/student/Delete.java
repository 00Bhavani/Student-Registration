package com.student;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/delete")
public class Delete extends HttpServlet {
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	// TODO Auto-generated method stub
	int id =Integer.parseInt(req.getParameter("id"));
	String query = "DELETE FROM STUDENTTABLE WHERE ID=?";
	int i = 0;
	PrintWriter out = resp.getWriter();
	resp.setContentType("text/html");
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Students","root","bhavani09@");
	PreparedStatement ps = con.prepareStatement(query);
	ps.setInt(1, id);
	i = ps.executeUpdate();
	} catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	if(i>0) {
		out.println("<h1>Delete Successfull</h1");
	} else {
		out.println("<h1>Delete failed</h1>");
	}
	
	
}
}
