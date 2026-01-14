package com.student;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class Login extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String s_id = req.getParameter("id");
		int sid=0;
		int id = Integer.parseInt(s_id); //converting integer id to string by using parsing 
		String name = null;
		String branch = null;
		
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Students","root","bhavani09@");
		String query = "SELECT * FROM STUDENTTABLE WHERE ID=?";
		PreparedStatement ps = con.prepareStatement(query);
//		PrintWriter out=resp.getWriter();
//		resp.setContentType("text/html");
		ps.setInt(1,id);
		ResultSet rs = ps.executeQuery();
	if(rs.next()) {
			 sid = rs.getInt("id");
			 name = rs.getString("name");
			 branch = rs.getString("branch");	
			// out.println("<h1>Welcome"+ name+ "</h1>");
			 
			 req.setAttribute("message", "Login done");
			 req.setAttribute("id",sid);
			 req.setAttribute("name", name);
			 req.setAttribute("branch",branch);
			 RequestDispatcher rd = req.getRequestDispatcher("dashboard.jsp");
			 rd.forward(req, resp);
			 
			 
		} else {
			RequestDispatcher rd = req.getRequestDispatcher("Login.jsp");
			rd.forward(req, resp);
		}
		
	} catch (ClassNotFoundException | SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}	
		
	
	}
	

}
