<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="org.example.model.*" %>
<html>
<head>
    <title>Edit Profile - TaxiForMe</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="css/styles.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark">
    <div class="container-fluid">
        <a class="navbar-brand" href="index.jsp">
            <img src="images/taxi1.png" alt="TaxiForMe" height="40" class="d-inline-block align-top me-2">
            TaxiForMe
        </a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item">
                    <a class="nav-link" href="index.jsp">Home</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link active" href="profile.jsp">Profile</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="auth?action=logout">Logout</a>
                </li>
            </ul>
        </div>
    </div>
</nav>

<div class="container mt-5">
    <h2>Edit Profile</h2>
    <%
        String role = (String) session.getAttribute("role");
        Object user = session.getAttribute("user");
        String id = "", name = "", email = "";
        if ("user".equals(role)) {
            User u = (User) user;
            id = u.getId();
            name = u.getName();
            email = u.getEmail();
        } else if ("driver".equals(role)) {
            Driver d = (Driver) user;
            id = d.getId();
            name = d.getName();
            email = d.getEmail();
        } else if ("admin".equals(role)) {
            Admin a = (Admin) user;
            id = a.getId();
            name = a.getName();
            email = a.getEmail();
        }
    %>
    <form action="profile" method="post">
        <input type="hidden" name="id" value="<%= id %>">
        <input type="hidden" name="action" value="update">
        <div class="mb-3">
            <label for="name" class="form-label">Full Name</label>
            <input type="text" name="name" id="name" class="form-control" value="<%= name %>" required>
        </div>
        <div class="mb-3">
            <label for="email" class="form-label">Email</label>
            <input type="email" name="email" id="email" class="form-control" value="<%= email %>" required>
        </div>
        <div class="d-grid">
            <button type="submit" class="btn btn-primary btn-lg">Update Profile</button>
        </div>
    </form>
    <% if ("user".equals(role) || "driver".equals(role)) { %>
    <form action="profile" method="post" class="mt-3">
        <input type="hidden" name="id" value="<%= id %>">
        <input type="hidden" name="action" value="delete">
        <div class="d-grid">
            <button type="submit" class="btn btn-danger btn-lg" onclick="return confirm('Are you sure you want to delete your account? This action cannot be undone.');">Delete Account</button>
        </div>
    </form>
    <% } %>
</div>

<footer>
    <p>© 2023 TaxiForMe. All rights reserved.</p>
</footer>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script src="js/scripts.js"></script>
</body>
</html>