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

@WebServlet("/update")
public class Update extends HttpServlet{
	 @Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		String s_id = req.getParameter("id");
//			int sid=0;
//			int id = Integer.parseInt(s_id);
		int id = Integer.parseInt(req.getParameter("id"));
		String name=req.getParameter("name");
		String branch = req.getParameter("branch");
		String query = "UPDATE studenttable SET name=?, branch=? WHERE id=?";
        int i = 0;
        PrintWriter out = resp.getWriter();
        resp.setContentType("text/html");
        try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Students","root","bhavani09@");
		PreparedStatement ps = con.prepareStatement(query);
		ps.setString(1,name);
		ps.setString(2, branch);
		ps.setInt(3, id);
		i = ps.executeUpdate();
        } catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
        if(i>0) {
        	out.println("<h1>Updated Successfully </h1>");
        } else {
        	out.println("<h1> Update failed</h1>");
        }
	}

}
