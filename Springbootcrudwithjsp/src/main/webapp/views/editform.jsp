<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="forms" 
     uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Registration</title>
</head>
 <style>
 .error{
 color: red;
 font-size : large;
 }
 </style>
<body>
<h2>------ Student Details -------</h2>
<forms:form action="${pageContext.request.contextPath}/update" modelAttribute="student" method="post">
<table>
<tr><td><forms:label path="studentId">StudentId(*)</forms:label></td>
<td><forms:input path="studentId" readonly="true"/>
</td></tr>
<tr><td><forms:label path="name">Name</forms:label></td>
<td><forms:input path="name"/>
<tr><td><forms:label path="course">Course</forms:label></td>
<td><forms:input path="course"/>
</td></tr>
<tr><td><Input type="submit" value="update"></td></tr>
</table>
</forms:form>
</body>
</html>