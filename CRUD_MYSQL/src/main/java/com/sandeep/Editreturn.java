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

public class Editreturn extends HttpServlet {
	

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter pw=response.getWriter();
		
		String eid=request.getParameter("id");
		
		String msg=request.getParameter("msg");
		if("valid".equals(msg))
		{
			pw.println("<h2 style='color:green;' align='center'>Record Updated Successfully</h2>");
		}
		if("invaid".equals(msg))
		{
			pw.println("<h2 style='color:red;' align='center'>Something Went Wrong!..</h2>");
		}
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost/sandeep","root","root");
			PreparedStatement ps=(PreparedStatement) con.prepareStatement("select * from employee where id=?");
			ps.setString(1, eid);
			
			ResultSet rs=ps.executeQuery();
			while(rs.next())
			{
				pw.println("<h1 style='color:blue;'>Edit Form</h1>");
				pw.println("<form action='EditServlet' method='POST' ");
				    pw.println("<table>");
				    pw.println("<tr><th> ID:</th>  <td><input type='text' name='empid' id='empid' value='"+ rs.getString("id")+"' readonly/> </td></tr><br><br>");
				    pw.println("<tr><th> Name:</th>  <td><input type='text' name='ename' id='empid' value='"+ rs.getString("name")+"'/> </td></tr><br><br>");
				    pw.println("<tr><th> Password:</th>  <td><input type='password' name='epass' id='empid' value='"+ rs.getString("password")+"'/> </td></tr><br><br>");
				    pw.println("<tr><th> Email:</th>  <td><input type='Email' name='eemail' id='empid' value='"+ rs.getString("email")+"'/> </td></tr><br><br>");
				    pw.println("<tr><th> City:</th>  <td><input type='text' name='ecity' id='empid' value='"+ rs.getString("city")+"'/> </td></tr><br><br>");

				    
				    pw.println("<tr><td colspan='2'><input type='submit' value='Save' </td></tr>");
				      
				   
				pw.println("</table>");
				pw.println("</form>");
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		
		
	}

}
