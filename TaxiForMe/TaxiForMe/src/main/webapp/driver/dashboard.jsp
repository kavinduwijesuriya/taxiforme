<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="org.example.util.FileUtil, org.example.model.Driver, java.util.List" %>
<html>
<head>
    <title>Driver Dashboard - TaxiForMe</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="../css/styles.css" rel="stylesheet">
    <style>
        .rating-badge {
            font-size: 0.9rem;
            padding: 0.25em 0.4em;
            min-width: 2.5em;
        }
        .rating-5 { background-color: #28a745; }
        .rating-4 { background-color: #5cb85c; }
        .rating-3 { background-color: #ffc107; color: #212529; }
        .rating-2 { background-color: #fd7e14; }
        .rating-1 { background-color: #dc3545; }
    </style>
</head>
<body>
<div class="container mt-4">
    <div class="card mb-4">
        <div class="card-body">
            <h2 class="card-title">Driver Dashboard</h2>
            <%
                Driver driver = (Driver) session.getAttribute("user");
                double avgRating = driver.getRating();
                int ratingClass = (int) Math.round(avgRating);
            %>
            <div class="d-flex justify-content-between align-items-center">
                <div>
                    <p class="mb-1"><strong>Name:</strong> <%= driver.getName() %></p>
                    <p class="mb-1"><strong>Email:</strong> <%= driver.getEmail() %></p>
                </div>
                <div class="text-end">
                    <span class="badge rating-badge rating-<%= ratingClass %>">
                        <%= String.format("%.1f", avgRating) %>
                    </span>
                    <span class="text-muted small">(<%= driver.getRatingCount() %> ratings)</span>
                </div>
            </div>
            <a href="../profile.jsp" class="btn btn-secondary mt-2">Edit Profile</a>
        </div>
    </div>

    <h3 class="mb-3">Past Trips</h3>
    <div class="table-responsive">
        <table class="table table-hover">
            <thead class="table-light">
            <tr>
                <th>Trip ID</th>
                <th>From</th>
                <th>To</th>
                <th>Status</th>
                <th class="text-end">Rating</th>
            </tr>
            </thead>
            <tbody>
            <%
                List<String> trips = FileUtil.readAll("trips.txt");
                for (String trip : trips) {
                    String[] parts = trip.split("\\|");
                    if (parts.length >= 6 && parts[2].equals(driver.getId())) {
                        String status = parts[5];
                        String ratingDisplay = "N/A";

                        if (parts.length > 6 && !parts[6].isEmpty()) {
                            try {
                                double rating = Double.parseDouble(parts[6]);
                                int roundedRating = (int) Math.round(rating);
                                ratingDisplay = String.format(
                                        "<span class='badge rating-badge rating-%d'>%.1f</span>",
                                        roundedRating, rating);
                            } catch (NumberFormatException e) {
                                ratingDisplay = "Invalid";
                            }
                        }
            %>
            <tr>
                <td><%= parts[0] %></td>
                <td><%= parts[3] %></td>
                <td><%= parts[4] %></td>
                <td>
                        <span class="badge <%= "COMPLETED".equals(status) ? "bg-success" : "bg-secondary" %>">
                            <%= status %>
                        </span>
                </td>
                <td class="text-end"><%= ratingDisplay %></td>
            </tr>
            <% } } %>
            </tbody>
        </table>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>