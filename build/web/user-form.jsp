<%@ page import="model.User" %>
<%
    User user = (User) request.getAttribute("user");
    boolean isEdit = (user != null);
%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title><%= isEdit ? "Edit User" : "Add User" %></title>
  <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
  <div class="card">
    <h2 style="margin-bottom:6px"><%= isEdit ? "Edit User" : "Add New User" %></h2>
    <div class="subtitle" style="margin-bottom:12px">Enter user information and click Save</div>

    <form action="users" method="post">
      <input type="hidden" name="action" value="<%= isEdit ? "update" : "insert" %>">
      <% if (isEdit) { %>
        <input type="hidden" name="id" value="<%=user.getId()%>">
      <% } %>

      <div class="form-grid">
        <div class="form-row">
          <label>Username</label>
          <input type="text" name="username" required value="<%= isEdit? user.getUsername() : "" %>">
        </div>

        <div class="form-row">
          <label>Email</label>
          <input type="email" name="email" required value="<%= isEdit? user.getEmail() : "" %>">
        </div>

        <div class="form-row">
          <label>Country</label>
          <input type="text" name="country" value="<%= isEdit? user.getCountry() : "" %>">
        </div>

        <div class="form-row">
          <label>Role</label>
          <select name="role">
            <option value="User" <%= isEdit && "User".equals(user.getRole()) ? "selected": "" %>>User</option>
            <option value="Admin" <%= isEdit && "Admin".equals(user.getRole()) ? "selected": "" %>>Admin</option>
            <option value="Moderator" <%= isEdit && "Moderator".equals(user.getRole()) ? "selected": "" %>>Moderator</option>
          </select>
        </div>

        <div class="form-row">
          <label>Status</label>
          <div>
            <input type="checkbox" name="status" <%= (isEdit? user.isStatus() : true) ? "checked" : "" %> > Active
          </div>
        </div>

        <div class="form-row">
          <label>Password</label>
          <input type="password" name="password" value="<%= isEdit? user.getPassword() : "" %>" required>
        </div>

        <div class="form-row">
          <label>Date of Birth</label>
          <input type="date" name="dob" value="<%= isEdit && user.getDob()!=null? user.getDob() : "" %>">
        </div>
      </div>

      <div class="form-actions">
        <button type="submit" class="btn btn-add">Save</button>
        <a href="users" class="btn btn-outline">Cancel</a>
      </div>
    </form>

  </div>
</div>
</body>
</html>
