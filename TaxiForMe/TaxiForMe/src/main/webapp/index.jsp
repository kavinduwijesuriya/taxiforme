<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>TaxiForMe</title>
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
                    <a class="nav-link" href="login.jsp">Sign In</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="register.jsp">Register</a>
                </li>
            </ul>
        </div>
    </div>
</nav>

<div class="header-bg">
    <div class="header-title">
        <h1>Welcome to TaxiForMe</h1>
        <p class="lead">Your premium taxi service</p>
    </div>
</div>

<div class="container text-center">
    <div class="row">
        <div class="col-md-6 mx-auto">
            <h2>Book a ride in seconds</h2>
            <p>Fast, reliable, and luxurious transportation at your fingertips</p>
            <div class="d-grid gap-2">
                <a href="login.jsp" class="btn btn-primary btn-lg">Sign In</a>
                <a href="register.jsp" class="btn btn-secondary btn-lg">Register</a>
            </div>
        </div>
    </div>
</div>

<footer>
    <p>&copy; 2023 TaxiForMe. All rights reserved.</p>
</footer>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script src="js/scripts.js"></script>
</body>
</html>