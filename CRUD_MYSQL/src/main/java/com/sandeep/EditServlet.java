package com.sandeep;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.mysql.jdbc.PreparedStatement;

/**
 * Servlet implementation class EditServlet
 */
public class EditServlet extends HttpServlet {
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		
		                
		try{
			String eid=request.getParameter("empid");
			String ename=request.getParameter("ename");
		    String epass=request.getParameter("epass");
			String email=request.getParameter("eemail");
			String ecity=request.getParameter("ecity");
			
			  Class.forName("com.mysql.jdbc.Driver");
			  Connection con=DriverManager.getConnection("jdbc:mysql://localhost/sandeep","root","root");
			  Statement stmt= con.createStatement();
			   
			   
			   int i=stmt.executeUpdate("update employee set password ='"+epass+"',email='"+email+"',name='"+ename+"',city='"+ecity+"' where id='"+eid+"' ");
			   
			  // out.println("<font color='green'>Record Updated</font>"+i);
			   
			   
				   response.sendRedirect("Editreturn?msg=valid");
			  
		}
		catch(Exception ex)
		{
			System.out.println(ex);
			response.sendRedirect("Editreturn?msg=invalid");
		}
		
		
	}

}
