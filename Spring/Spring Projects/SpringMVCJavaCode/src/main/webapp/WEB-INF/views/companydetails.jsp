<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored = "false" %>
    <%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Company DEtails</title>
</head>
<body>
<h1> Company List is given below </h1>
<c:forEach  var="comp" items="${companies}">
${comp}
Name      : ${comp.title}
Turnover  : ${comp.turnover}
GSTinno   : ${comp.gstinno}
Address   : ${comp.address}



</c:forEach>
</body>
</html>