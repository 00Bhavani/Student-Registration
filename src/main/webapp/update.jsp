<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>Update Student</h1>
<form action ="update" method="post">
Enter ID: <input type ="number" name="id"><br><br>
Enter new name: <input type="text" name="name"><br><br>
Enter new branch: <input type="text" name="branch"><br><br>
<input type="submit" value="Update">

<a href = "dashboard.jsp">Back</a>
</form>
</body>
</html>