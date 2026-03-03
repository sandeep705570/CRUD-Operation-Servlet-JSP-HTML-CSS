package com.sandeep;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.DriverManager;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.mysql.jdbc.Connection;
import com.mysql.jdbc.PreparedStatement;
import com.mysql.jdbc.Statement;

public class showData extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
        
		String msg=request.getParameter("msg");
		if("valid".equals(msg))
		{
			out.println("<h2 style='color:green;' align='center'>Record Deleted Successfully</h2>");
		}
		if("invaid".equals(msg))
		{
			out.println("<h2 style='color:red;' align='center'>Something Went Wrong!..</h2>");
		}
			
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost/sandeep","root","root");
			
			Statement stmt=(Statement) con.createStatement();
			
		    ResultSet rs=stmt.executeQuery("select*from employee");
		    
		    out.println("<h1 style='color:blue;' align='center'><u> Show Employee Record</u></h1>");
		    ;
		    
		    out.println("<table align='center' cellspacing='1' width='00px' border='1'  style='background-color: white;'>  ");
		     out.println("<tr style='background-color: green;'>");
		        out.println("<td><b> ID </b></td>");
		        out.println("<td><b>  Name </b></td>");
		        out.println("<td><b> Password </b></td>");
		        out.println("<td><b> Email </b></td>");
		        out.println("<td><b> City </b></td>");
		        out.println("<td><b> Edit </b></td>");
		        out.println("<td><b> Delete </b></td>");
		     out.println("</tr>");
		    
		     while(rs.next())
		     {
		    	 out.println("<tr>");
		    	 out.println("<td style='bgcolor:gray'>" +rs.getString("id") +"</td>");
		    	 out.println("<td>"+rs.getString("name")+"</td>");
		    	 out.println("<td>"+rs.getString("password")+"</td>");
		    	 out.println("<td>"+rs.getString("email")+"</td>");
		    	 out.println("<td>"+rs.getString("city")+"</td>");
		    	 out.println("<td>" + "<a href='Editreturn?id="+ rs.getString("id")+ "'>Edit</a>"+"</td>");
		    	 out.println("<td>"+"<a href='deleteData?id="+rs.getString("id") + "'>Delete</a>" + "</td>");
		    	 
		    	 out.println("</tr>");
		    	
		     }
		   
		     out.println("</table></br>"); 
		     out.println("<a href='index.jsp' style='align:center;'>Go to Register Page</a>");
		    /*
		    
		    while(rs.next())
		    {
		    	System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getString(5));
		    }
			*/
		}
		catch(Exception ex)
		{
			System.out.println(ex);
		}
	}
} 