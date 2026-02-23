<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="org.example.util.FileUtil, org.example.model.Driver, java.util.List, java.util.logging.Logger" %>
<%@ page import="java.io.IOException" %>
<%!
    private static final Logger LOGGER = Logger.getLogger("ride.jsp");
%>
<%
    String driverId = (String) request.getAttribute("driverId");
    String tripId = (String) request.getAttribute("tripId");
    Driver driver = null;

    if (driverId != null) {
        try {
            for (String line : FileUtil.readAll("driver.txt")) {
                if (line.startsWith(driverId)) {
                    driver = Driver.fromLine(line);
                    LOGGER.info("Found driver for ID: " + driverId);
                    break;
                }
            }
            if (driver == null) {
                LOGGER.warning("No driver found for ID: " + driverId);
            }
        } catch (IOException e) {
            LOGGER.severe("Failed to read driver.txt: " + e.getMessage());
            request.setAttribute("error", "Error loading driver information");
        }
    } else {
        LOGGER.warning("No driverId provided to ride.jsp");
    }
%>
<html>
<head>
    <title>Ride Details - TaxiForMe</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-5">
    <% if (request.getAttribute("error") != null) { %>
    <div class="alert alert-danger"><%= request.getAttribute("error") %></div>
    <% } %>
    <% if (driverId == null || tripId == null) { %>
    <div class="alert alert-danger">Invalid ride request: Missing driver or trip information</div>
    <% } else { %>
    <div class="card">
        <div class="card-header">
            <h3>Your Ride Details</h3>
        </div>
        <div class="card-body">
            <% if (driver != null) { %>
            <h4>Assigned Driver</h4>
            <p><strong>Name:</strong> <%= driver.getName() %></p>
            <p><strong>Rating:</strong> <%= String.format("%.1f", driver.getRating()) %></p>

            <hr>
            <h4>Trip Information</h4>
            <p><strong>Trip ID:</strong> <%= tripId %></p>

            <form action="ride" method="post" class="mt-4">
                <input type="hidden" name="action" value="complete">
                <input type="hidden" name="tripId" value="<%= tripId %>">
                <input type="hidden" name="driverId" value="<%= driverId %>">

                <div class="mb-3">
                    <label class="form-label">Rate your driver (1-5)</label>
                    <select name="rating" class="form-select" required>
                        <option value="5">5 - Excellent</option>
                        <option value="4">4 - Good</option>
                        <option value="3">3 - Average</option>
                        <option value="2">2 - Poor</option>
                        <option value="1">1 - Terrible</option>
                    </select>
                </div>

                <button type="submit" class="btn btn-primary">Complete Ride</button>
            </form>
            <% } else { %>
            <div class="alert alert-warning">Driver information not available</div>
            <% } %>
        </div>
    </div>
    <% } %>
</div>
</body>
</html>