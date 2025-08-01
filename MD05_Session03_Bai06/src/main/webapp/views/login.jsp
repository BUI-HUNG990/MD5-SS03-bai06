<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Đăng nhập</title></head>
<body>
<h2>Đăng nhập hệ thống</h2>
<form action="login" method="post">
    Tên đăng nhập: <input type="text" name="username"/><br/>
    Mật khẩu: <input type="password" name="password"/><br/>
    <input type="submit" value="Đăng nhập"/>
</form>
<p><%= request.getAttribute("error") == null ? "" : request.getAttribute("error") %></p>
</body>
</html>
