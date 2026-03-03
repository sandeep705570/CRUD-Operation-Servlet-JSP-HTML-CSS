package com.sandeep;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.DriverManager;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.mysql.jdbc.Connection;
import com.mysql.jdbc.PreparedStatement;

public class deleteData extends HttpServlet {
	
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	   response.setContentType("text/html");
	   PrintWriter out=response.getWriter();
	  // out.println("Delete page working");
	   
	   String empid=request.getParameter("id");
	   
	   try {
		   Class.forName("com.mysql.jdbc.Driver");
			  Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost/sandeep","root","root");
			  
			  PreparedStatement ps=(PreparedStatement) con.prepareStatement("delete  from employee where id = ?");
		      ps.setString(1, empid); 
		   
		   int i =ps.executeUpdate();
		      if(i>0)
		      {
		    	  response.sendRedirect("showData?msg=valid");
		      }
	   }
	   catch(Exception ex) {
		   System.out.println(ex);
		   response.sendRedirect("showData?msg=invalid");
	   }
	   
	   
	}
}
