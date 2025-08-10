<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Thông Tin Cá Nhân</title>
</head>
<body>
<form:form modelAttribute="userProfile" method="post" action="upload">
    <h2>Thông tin người dùng:</h2>
    <p>Tên người dùng: ${username}</p>
    <p>Ảnh đại diện:</p>
    <img src="${avatarPath}" width="150" height="150"/>
    <br/><br/>
</form:form>

<a href="${pageContext.request.contextPath}/">Quay lại</a></body>
</html>
