package com.student;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/signup")
public class Test1 extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name=req.getParameter("name");
		String branch=req.getParameter("branch");
		String query="insert into studenttable values(0,?,?)";
		int i=0;
//		PrintWriter out=resp.getWriter();
//		resp.setContentType("text/html");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection  con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Students","root","bhavani09@");
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, name);
			ps.setString(2, branch);
			i=ps.executeUpdate();
		System.out.print("I_Value:" + i);
		
			
		} catch (ClassNotFoundException | SQLException e) {
		
			e.printStackTrace();
		}
		if(i>0) {
			req.setAttribute("message", "signup successfull");
			RequestDispatcher rd = req.getRequestDispatcher("Login.jsp");
			rd.forward(req, resp);
			//out.println("<h1>signup successfull</h1>");
			}else {
			    //out.println("<h1> signup failed </h1>");
				req.setAttribute("message", "Failed");
				RequestDispatcher rd = req.getRequestDispatcher("signup.jsp");
				rd.forward(req, resp);
	           }
		
	}
	

}
