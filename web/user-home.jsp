<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.User" %>
<%
    User loggedUser = (User) session.getAttribute("loggedUser");
    if (loggedUser == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>User Home</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"/>
</head>
<body class="container mt-5">

<h2 class="mb-4">Thông tin cá nhân</h2>

<%-- Hiển thị thông tin user dưới dạng bảng --%>
<table class="table table-bordered w-50">
    <tr>
        <th>ID</th>
        <td><%= loggedUser.getId() %></td>
    </tr>
    <tr>
        <th>Username</th>
        <td><%= loggedUser.getUsername() %></td>
    </tr>
    <tr>
        <th>Email</th>
        <td><%= loggedUser.getEmail() %></td>
    </tr>
    <tr>
        <th>Role</th>
        <td><%= loggedUser.getRole() %></td>
    </tr>
</table>

<hr>

<h3>Cập nhật thông tin</h3>
<form action="user-update" method="post" class="w-50">
    <input type="hidden" name="id" value="<%= loggedUser.getId() %>"/>

    <div class="mb-3">
        <label class="form-label">Họ tên</label>
        <input type="text" name="fullname" class="form-control" value="<%= loggedUser.getUsername() %>" required/>
    </div>

    <div class="mb-3">
        <label class="form-label">Email</label>
        <input type="email" name="email" class="form-control" value="<%= loggedUser.getEmail() %>" required/>
    </div>

    <div class="mb-3">
        <label class="form-label">Mật khẩu mới</label>
        <input type="password" name="password" class="form-control"/>
        <small class="text-muted">Để trống nếu không muốn đổi</small>
    </div>

    <button type="submit" class="btn btn-primary">Cập nhật</button>
    <a href="login?action=logout" class="btn btn-danger">Đăng xuất</a>
</form>

</body>
</html>
