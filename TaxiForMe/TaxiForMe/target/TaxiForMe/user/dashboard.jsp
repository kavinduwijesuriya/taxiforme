<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="org.example.model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("../login.jsp");
        return;
    }
%>
<html>
<head>
    <title>User Dashboard - TaxiForMe</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="../css/styles.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark">
    <div class="container-fluid">
        <a class="navbar-brand" href="../index.jsp">
            <img src="../images/taxi1.png" alt="TaxiForMe" height="40" class="d-inline-block align-top me-2">
            TaxiForMe
        </a>
        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item">
                    <a class="nav-link active" href="#">Dashboard</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="../profile.jsp">Profile</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="../ride.jsp">Rides</a>
                </li>
            </ul>
        </div>
    </div>
</nav>

<div class="container mt-5">
    <% if (request.getParameter("tripCompleted") != null) { %>
    <div class="alert alert-success">
        <h4 class="alert-heading">Trip Completed!</h4>
        <p>Thank you for using TaxiForMe. Your driver has been rated.</p>
    </div>
    <% } %>

    <div class="row">
        <div class="col-md-8">
            <h2>Welcome, <%= user.getName() %>!</h2>
            <p class="text-muted">What would you like to do today?</p>
        </div>
        <div class="col-md-4 text-end">
            <a href="../profile.jsp" class="btn btn-outline-secondary">
                Edit Profile
            </a>
        </div>
    </div>

    <div class="card mt-4">
        <div class="card-header">
            <h4>Request a New Ride</h4>
        </div>
        <div class="card-body">
            <form action="../ride" method="post">
                <input type="hidden" name="action" value="request">
                <div class="mb-3">
                    <label for="pickup" class="form-label">Pickup Location</label>
                    <input type="text" name="pickup" id="pickup" class="form-control" required>
                </div>
                <div class="mb-3">
                    <label for="destination" class="form-label">Destination</label>
                    <input type="text" name="destination" id="destination" class="form-control" required>
                </div>
                <button type="submit" class="btn btn-primary">
                    Request Ride
                </button>
            </form>
        </div>
    </div>

    <!-- Future enhancement: Trip history could go here -->
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>