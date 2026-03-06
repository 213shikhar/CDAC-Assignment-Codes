<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored = "false"%>
    <%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>bill.jsp</title>
</head>
<body>
<h1 style="text-align:center"> Item List is given below </h1>
<c:forEach  var="item" items="${items}">
	Name      : ${item.id}
	Category  : ${item.name}
	Rate   : ${item.rate}
	Quantity   : ${item.quantity}
<a href='searchitem/${item.id }'>Edit</a>|
<a href='delitem/${item.id }'>Delete</a><br><hr>
</c:forEach>

</body>
</html>