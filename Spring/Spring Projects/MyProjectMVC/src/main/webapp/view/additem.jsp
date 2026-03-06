<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib uri="http://www.springframework.org/tags/form" prefix="forms" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>!!!! Menu Order Item Page !!!!</title>
</head>
<style>
	.error{
		color:red;
	font-size:large;
	}
</style>
<body>
<h2>------ Menu Item-------</h2>
<forms:form action="orders" modelAttribute="item" method="Post">
<table>
<tr>
	<td>
		<forms:label path="id">ItemID(*)</forms:label>
	</td>
	<td>
		<forms:input path="id"/>
		<forms:errors path="id" class="error"></forms:errors>
	</td>
</tr>
<tr><td><forms:label path="category">ItemCategory</forms:label></td>
<td><forms:input path="category"/><forms:errors path="category" class="error"/></td></tr>


<tr><td><forms:label path="name">ItemName</forms:label></td>
<td><forms:input path="name"/><forms:errors path="name" class="error"/></td></tr>


<tr><td><forms:label path="rate">ItemRate</forms:label></td>
<td><forms:input path="rate"/><forms:errors path="rate" class="error"/></td></tr>


<tr><td><forms:label path="quantity">ItemQty</forms:label></td>
<td><forms:input path="quantity"/><forms:errors path="quantity" class="error"/></td></tr>


<tr><td><Input type="submit" value="PlaceOrder"></td></tr>
</table>


</forms:form>


</body>
</html>