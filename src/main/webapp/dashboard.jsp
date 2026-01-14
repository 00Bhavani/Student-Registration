<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<% int id = (int)request.getAttribute("id");%>
<%String name = (String)request.getAttribute("name"); %>
<%String branch = (String)request.getAttribute("branch"); %>
<%if(request.getAttribute("message")!=null){ %>
<h1>Welcome <%=name %></h1>
<%=request.getAttribute("message") %>
<%} %>

<table border = "1">
<tr>
<td>id</td>
<td>name</td>
<td>branch</td>
</tr>
<tr>
<td><%=id %></td>
<td><%=name %></td>
<td><%=branch %></td>
</tr>
</table>
<a href = "update.jsp">Back</a>
</body>
</html>