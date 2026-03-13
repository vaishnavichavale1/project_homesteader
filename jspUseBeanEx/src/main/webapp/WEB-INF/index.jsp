<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<jsp:useBean id="c1" class="test.Calculator" />
<jsp:setProperty property="name" name="c1" param="username" />

<%
int no = c1.cube(7);                
out.println("cube: " + no);         
out.println("Name: " + c1.getName());
%>

</body>
</html>
