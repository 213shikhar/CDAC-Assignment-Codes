<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="forms" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>!!!! Menu Edit Item Page !!!!</title>
</head>
<body>
<h2>------ Menu Edit Item Page -------</h2>
<forms:form action="${pageContext.request.contextPath}/updateitem" modelAttribute="item" method ="Post">
<table>
<tr><td><forms:label path="id">ItemID</forms:label></td>
<td><forms:input path="id" disabled="disabled"/></td></tr>
<tr><td><forms:label path="category">ItemCategory</forms:label></td>
<td><forms:input path="category"/></td></tr>

<tr><td><forms:label path="name">ItemName</forms:label></td>
<td><forms:input path="name"/></td></tr>

<tr><td><forms:label path="rate">ItemRate</forms:label></td>
<td><forms:input path="rate"/></td></tr>

<tr><td><forms:label path="quantity">ItemQty</forms:label></td>
<td><forms:input path="quantity"/></td></tr>

<tr><td><Input type="submit" value="UpdateItem"></td></tr>
</table>
</forms:form>


</body>
</html>