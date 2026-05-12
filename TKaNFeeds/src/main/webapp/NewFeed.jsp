<%@ page language="java" contentType="text/html; charset=UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <style>
        .post-card { border: 1px solid #ddd; margin: 10px 0; padding: 15px; border-radius: 8px; }
        .author { font-weight: bold; color: #1877f2; }
        .time { font-size: 12px; color: gray; }
    </style>
</head>
<body>
    <h2>Bảng tin của bạn</h2>
    <hr>
    <c:forEach items="${listFeed}" var="p">
        <div class="post-card">
            <div class="author">${p.fullName}</div>
            <div class="time">${p.createdAt}</div>
            <p>${p.content}</p>
        </div>
    </c:forEach>
</body>
</html>