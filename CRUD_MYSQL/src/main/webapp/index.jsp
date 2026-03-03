<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
  <h1 >Employee Record</h1>
  
  <%
  String msg=request.getParameter("msg");
   if("done".equals(msg))
   {
  %>
  <h3 style="color:green;">Record Updated Successfully</h3>
  <%} %>
  
  <%
  if("wrong".equals(msg))
  {
  %>
  <h3 style="color:red;">Record Updated Successfully</h3>
  <%} %>
  
   <form action="SaveServlet" method="post">
     <blockquote>
     <table>
        <b>ID:</b><input type="text" name="eid" required><br><br>
        <b>Name:</b><input type="text" name="ename" required></br></br>
        <b>Password:</b><input type="password" name="epass" required><br><br>
        <b>Email:</b><input type="Email" name="emaile" required><br><br>
        <b>Address:</b><input type="text" name="adr" required><br><br>
       
        <input type="submit" value="login"> &nbsp &nbsp
        <a href="showData">Show Record</a>
    
     </table> 
     </blockquote>
      
   </form>
</body>
</html>