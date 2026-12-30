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
<h2>----STUDENT REGISTRATION----</h2>
<forms:form action="registration" modelAttribute="student" method="Post">
<table>
<tr><td><forms:label path="studentId">StudentId(*)</forms:label></td>
<td><forms:input path="studentId"/>
 <forms:errors path="studentId" cssclass="error"></forms:errors>
</td></tr>
<tr><td><forms:label path="name">Name</forms:label></td>
<td><forms:input path="name"/>
 <forms:errors path="name" cssclass="error"></forms:errors></td></tr> 
<tr><td><forms:label path="course">Course</forms:label></td>
<td><forms:input path="course"/>
 <forms:errors path="course" cssclass="error"/> 
</td></tr>
<tr><td><Input type="submit" value="Submit"></td></tr>
</table>
</forms:form>
</body>
</html>