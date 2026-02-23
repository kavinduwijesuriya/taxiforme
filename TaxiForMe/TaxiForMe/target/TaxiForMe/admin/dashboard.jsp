<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="org.example.util.FileUtil, org.example.model.*, java.util.List" %>
<html>
<head>
  <title>Admin Dashboard - TaxiForMe</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="../css/styles.css" rel="stylesheet">
</head>
<body>
<div class="container mt-5">
  <h2>Admin Dashboard</h2>
  <%
    Admin admin = (Admin) session.getAttribute("user");
    if (admin == null) {
      response.sendRedirect("../login.jsp");
      return;
    }
  %>
  <% if (request.getParameter("message") != null) { %>
  <div class="alert alert-success">
    <%= request.getParameter("message") %>
  </div>
  <% } %>
  <div class="card mb-4">
    <div class="card-body">
      <h3 class="card-title">Admin Profile</h3>
      <form action="../profile" method="post">
        <input type="hidden" name="action" value="update">
        <input type="hidden" name="id" value="<%= admin.getId() %>">
        <div class="mb-3">
          <label for="name" class="form-label">Full Name</label>
          <input type="text" name="name" id="name" class="form-control" value="<%= admin.getName() %>" required>
        </div>
        <div class="mb-3">
          <label for="email" class="form-label">Email</label>
          <input type="email" name="email" id="email" class="form-control" value="<%= admin.getEmail() %>" required>
        </div>
        <div class="d-flex gap-2">
          <button type="submit" class="btn btn-primary">Update Profile</button>
          <a href="../profile.jsp" class="btn btn-secondary">Go to Profile Page</a>
        </div>
      </form>
    </div>
  </div>
  <a href="../admin?action=sortDrivers" class="btn btn-info mb-3">Sort Drivers by Rating</a>
  <h3>Users</h3>
  <table class="table">
    <thead>
    <tr>
      <th>ID</th>
      <th>Username</th>
      <th>Name</th>
      <th>Email</th>
      <th>Action</th>
    </tr>
    </thead>
    <tbody>
    <%
      List<String> users = FileUtil.readAll("user.txt");
      for (String user : users) {
        User u = User.fromLine(user);
    %>
    <tr>
      <td><%= u.getId() %></td>
      <td><%= u.getUsername() %></td>
      <td><%= u.getName() %></td>
      <td><%= u.getEmail() %></td>
      <td>
        <form action="../admin" method="post" style="display:inline;">
          <input type="hidden" name="action" value="deleteUser">
          <input type="hidden" name="role" value="user">
          <input type="hidden" name="id" value="<%= u.getId() %>">
          <button type="submit" class="btn btn-danger btn-sm" onclick="return confirm('Are you sure you want to delete this user?')">Delete</button>
        </form>
      </td>
    </tr>
    <% } %>
    </tbody>
  </table>
  <h3>Drivers</h3>
  <table class="table">
    <thead>
    <tr>
      <th>ID</th>
      <th>Username</th>
      <th>Name</th>
      <th>Email</th>
      <th>Rating</th>
      <th>Action</th>
    </tr>
    </thead>
    <tbody>
    <%
      List<Driver> drivers = (List<Driver>) request.getAttribute("sortedDrivers");
      if (drivers == null) {
        for (String driver : FileUtil.readAll("driver.txt")) {
          Driver d = Driver.fromLine(driver);
    %>
    <tr>
      <td><%= d.getId() %></td>
      <td><%= d.getUsername() %></td>
      <td><%= d.getName() %></td>
      <td><%= d.getEmail() %></td>
      <td><%= d.getRating() %></td>
      <td>
        <form action="../admin" method="post" style="display:inline;">
          <input type="hidden" name="action" value="deleteUser">
          <input type="hidden" name="role" value="driver">
          <input type="hidden" name="id" value="<%= d.getId() %>">
          <button type="submit" class="btn btn-danger btn-sm" onclick="return confirm('Are you sure you want to delete this driver?')">Delete</button>
        </form>
      </td>
    </tr>
    <% } } else {
      for (Driver d : drivers) { %>
    <tr>
      <td><%= d.getId() %></td>
      <td><%= d.getUsername() %></td>
      <td><%= d.getName() %></td>
      <td><%= d.getEmail() %></td>
      <td><%= d.getRating() %></td>
      <td>
        <form action="../admin" method="post" style="display:inline;">
          <input type="hidden" name="action" value="deleteUser">
          <input type="hidden" name="role" value="driver">
          <input type="hidden" name="id" value="<%= d.getId() %>">
          <button type="submit" class="btn btn-danger btn-sm" onclick="return confirm('Are you sure you want to delete this driver?')">Delete</button>
        </form>
      </td>
    </tr>
    <% } } %>
    </tbody>
  </table>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script src="../js/scripts.js"></script>
</body>
</html>