package com.sandeep;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class SaveServlet extends HttpServlet {
	

	    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter pw=response.getWriter();
		//pw.print("Sandeep");
		
		String id=request.getParameter("eid");
		String n=request.getParameter("ename");
		String p=request.getParameter("epass");
		String e=request.getParameter("emaile");
		String c=request.getParameter("adr");
		pw.print(id);
		pw.print(n);
		pw.print(p);
		pw.print(e);
		pw.print(c);
		
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost/sandeep","root","root");
			PreparedStatement stmt=con.prepareStatement("insert into employee values(?,?,?,?,?)");
			stmt.setString(1, id);
			stmt.setString(2, n);
			stmt.setString(3, p);
			stmt.setString(4, e);
			stmt.setString(5, c);
			
			
		  int i=stmt.executeUpdate();
		  if(i>0) {
		     response.sendRedirect("index.jsp?msg=done");  
		  }
		  else
		  {
			  response.sendRedirect("index.jsp?msg=wrong");
			  
		  }
		  
		}
		catch(Exception eg) {
			System.out.println(eg);
		}
		
	}

}
