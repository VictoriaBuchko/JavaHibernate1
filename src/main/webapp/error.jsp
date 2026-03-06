<%--
  Created by IntelliJ IDEA.
  User: SunValley
  Date: 02.03.2026
  Time: 17:55
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Error</title>
</head>
<body>
<h1>Ошибка</h1>

<c:if test="${pageContext.exception != null}">
    <p>${pageContext.exception.message}</p>
</c:if>

<a href="list">Назад</a>

</body>
</html>
