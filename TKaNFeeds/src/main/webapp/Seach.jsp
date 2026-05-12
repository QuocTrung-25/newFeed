<%@ page language="java" contentType="text/html; charset=UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Tìm kiếm người dùng</title>
</head>
<c:if test="${mode == 'search'}">
    <h3>Kết quả tìm kiếm cho: ${param.keyword}</h3>
    <table border="1">
        <tr><th>Họ tên</th><th>Hành động</th></tr>
        <c:forEach items="${ketQua}" var="u">
            <tr>
                <td>${u.fullName}</td>
                <td><a href="Seach?action=follow&id=${u.userId}">Theo dõi</a></td>
            </tr>
        </c:forEach>
    </table>
</c:if>

<hr>

<c:if test="${mode == 'feed'}">
    <h3>Bài viết mới nhất từ bạn bè</h3>
    <c:forEach items="${listFeed}" var="p">
        <div style="border: 1px solid #ddd; margin-bottom: 10px; padding: 10px;">
            <strong style="color: blue;">${p.fullName}</strong> 
            <small style="color: gray;">(${p.createdAt})</small>
            <p>${p.content}</p>
        </div>
    </c:forEach>
</c:if>
</html>