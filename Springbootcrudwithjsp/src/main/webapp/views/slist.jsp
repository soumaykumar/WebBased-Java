
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Details List</title>
</head>
<body>
<table border="1">
    <tr>
        <th>StudentID</th>
        <th>StudentName</th>
        <th>Course</th>
        <th>Action</th>
    </tr>
    <c:forEach items="${studentlist}" var="stu">
        <tr>
            <td>${stu.studentId}</td>
            <td>${stu.name}</td>
            <td>${stu.course}</td>
            <td>
                <a href="searchitem/${stu.studentId}">Edit</a>
                <a href="delitem/${stu.studentId}">Delete</a>
            </td>
        </tr>
    </c:forEach>
</table>

</body>
</html>
