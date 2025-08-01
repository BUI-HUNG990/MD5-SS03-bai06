
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.md05_session03_bai06.model.Student" %>
<%@ page import="java.util.List" %>
<html>
<head><title>Danh sách sinh viên</title></head>
<body>
<h2>Danh sách sinh viên</h2>
<table border="1">
    <tr>
        <th>ID</th><th>Họ tên</th><th>Tuổi</th><th>Địa chỉ</th>
    </tr>
    <%
        List<Student> list = (List<Student>) request.getAttribute("students");
        for (Student s : list) {
    %>
    <tr>
        <td><%= s.getId() %></td>
        <td><%= s.getName() %></td>
        <td><%= s.getAge() %></td>
        <td><%= s.getAddress() %></td>
    </tr>
    <% } %>
</table>
</body>
</html>
