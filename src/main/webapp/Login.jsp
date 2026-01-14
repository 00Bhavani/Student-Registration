<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%if(request.getAttribute("message")!=null){ %>
<%=request.getAttribute("message") %>
<%} %>

<form action = "login" method = "post">
Enter  the ID:
<input type="number" name = "id">
<input type="submit" value = "Login">
Don't have an account<a href="signup.jsp">signup</a>
</form>
</body>
</html>