<%-- 
    Document   : user-list
    Created on : Sep 20, 2025, 6:00:30 AM
    Author     : ADMIN
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head><%@ page import="java.util.List, model.User" %>
<%
    List<User> list = (List<User>) request.getAttribute("listUser");
%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>User List</title>
  <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">
  <div class="card header">
    <div class="title">
      <div>
        <h1>User Management</h1>
        <div class="subtitle">CURD users</div>
      </div>
    </div>

    <div class="toolbar">
    <a href="users?action=new" class="btn btn-add">
        <!-- plus icon -->
        <svg width="14" height="14" viewBox="0 0 24 24" fill="none" style="margin-right:6px;">
          <path d="M12 5v14M5 12h14" stroke="white" stroke-width="2" stroke-linecap="round"/>
        </svg>
        Add User
    </a>
    
    <!-- Logout button -->
    <a href="${pageContext.request.contextPath}/login?action=logout" class="btn btn-logout">
        Logout
    </a>
</div>

  </div>

  <div class="card">
    <div class="table-wrap">
      <table class="table">
        <thead>
          <tr>
            <th>ID</th>
            <th>Username</th>
            <th>Email</th>
            <th>Country</th>
            <th>Role</th>
            <th>Status</th>
            <th>DOB</th>
            <th style="text-align:center">Actions</th>
          </tr>
        </thead>
        <tbody>
        <% if (list != null) {
            for (User u : list) { %>
              <tr>
                <td><%=u.getId()%></td>
                <td>
                  
                      <div style="font-weight:700"><%=u.getUsername()%></div>
                    
                    </div>
                  </div>
                </td>
                <td><%=u.getEmail()%></td>
                <td><%=u.getCountry()==null? "?": u.getCountry()%></td>
                <td><%=u.getRole()%></td>
                <td>
                  <span class="badge <%= u.isStatus() ? "active" : "inactive" %>">
                    <%= u.isStatus() ? "Active" : "Inactive" %>
                  </span>
                </td>
                <td><%= u.getDob()==null ? "?" : u.getDob() %></td>
                <td class="actions">
                  <a class="action-btn edit" href="users?action=edit&id=<%=u.getId()%>" title="Edit">
                    <svg viewBox="0 0 24 24"><path fill="currentColor" d="M3 17.25V21h3.75L17.81 9.94l-3.75-3.75L3 17.25zM20.71 7.04a1 1 0 0 0 0-1.41l-2.34-2.34a1 1 0 0 0-1.41 0l-1.83 1.83 3.75 3.75 1.83-1.83z"/></svg>
                    Edit
                  </a>
                  <a class="action-btn delete" href="users?action=delete&id=<%=u.getId()%>" onclick="return confirmDelete();" title="Delete">
                    <svg viewBox="0 0 24 24"><path fill="currentColor" d="M6 19a2 2 0 0 0 2 2h8a2 2 0 0 0 2-2V7H6v12zM19 4h-3.5l-1-1h-5l-1 1H5v2h14V4z"/></svg>
                    Delete
                  </a>
                </td>
              </tr>
        <%   }
           } %>
        </tbody>
      </table>
    </div>
  </div>
</div>

<script>
  function confirmDelete(){
    return confirm('Are you sure you want to delete this user?');
  }
  // optional: highlight search param, etc.
</script>
</body>
</html>
