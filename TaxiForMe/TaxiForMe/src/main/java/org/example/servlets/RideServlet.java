package org.example.servlets;

import org.example.model.Driver;
import org.example.model.User;
import org.example.util.DriverQueue;
import org.example.util.FileUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;

@WebServlet("/ride")
public class RideServlet extends HttpServlet {
    private static final Logger LOGGER = Logger.getLogger(RideServlet.class.getName());
    private static final String DRIVER_FILE = "driver.txt";
    private static final String TRIPS_FILE = "trips.txt";

    @Override
    public void init() throws ServletException {
        FileUtil.setServletContext(getServletContext());
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        HttpSession session = request.getSession();
        if ("request".equals(action)) {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                LOGGER.warning("Ride request attempted without logged-in user");
                request.setAttribute("error", "Please log in to request a ride");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
                return;
            }
            String userId = user.getId();
            String from = request.getParameter("pickup");
            String to = request.getParameter("destination");
            if (from == null || to == null || from.trim().isEmpty() || to.trim().isEmpty()) {
                LOGGER.warning("Invalid pickup or destination");
                request.setAttribute("error", "Pickup and destination are required");
                request.getRequestDispatcher("/user/dashboard.jsp").forward(request, response);
                return;
            }

            String driverId = DriverQueue.getInstance().assignNextDriver();
            if (driverId == null) {
                LOGGER.warning("No drivers available for ride request by user: " + userId);
                request.setAttribute("error", "No drivers available");
                request.getRequestDispatcher("/user/dashboard.jsp").forward(request, response);
                return;
            }

            // Validate driverId exists in driver.txt
            boolean driverExists = false;
            try {
                for (String line : FileUtil.readAll(DRIVER_FILE)) {
                    if (line.startsWith(driverId)) {
                        driverExists = true;
                        LOGGER.info("Validated driver ID: " + driverId);
                        break;
                    }
                }
            } catch (IOException e) {
                LOGGER.severe("Failed to read driver.txt: " + e.getMessage());
                request.setAttribute("error", "Error accessing driver data");
                request.getRequestDispatcher("/user/dashboard.jsp").forward(request, response);
                return;
            }
            if (!driverExists) {
                LOGGER.warning("Invalid driver ID assigned: " + driverId);
                DriverQueue.getInstance().returnDriver(driverId); // Return invalid driver to queue
                request.setAttribute("error", "Invalid driver assigned");
                request.getRequestDispatcher("/user/dashboard.jsp").forward(request, response);
                return;
            }

            String tripId = UUID.randomUUID().toString();
            String tripLine = tripId + "|" + userId + "|" + driverId + "|" + from + "|" + to + "|PENDING";
            try {
                FileUtil.appendLine(TRIPS_FILE, tripLine);
                LOGGER.info("Created trip: " + tripLine);
            } catch (IOException e) {
                LOGGER.severe("Failed to write to trips.txt: " + e.getMessage());
                DriverQueue.getInstance().returnDriver(driverId); // Return driver if trip creation fails
                request.setAttribute("error", "Error saving trip");
                request.getRequestDispatcher("/user/dashboard.jsp").forward(request, response);
                return;
            }

            request.setAttribute("driverId", driverId);
            request.setAttribute("tripId", tripId);
            request.getRequestDispatcher("/ride.jsp").forward(request, response);
        } else if ("complete".equals(action)) {
            User user = (User) session.getAttribute("user");
            if (user == null) {
                LOGGER.warning("Trip completion attempted without logged-in user");
                request.setAttribute("error", "Please log in to complete the ride");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
                return;
            }

            String tripId = request.getParameter("tripId");
            String driverId = request.getParameter("driverId");
            String ratingStr = request.getParameter("rating");
            double rating;
            try {
                rating = Double.parseDouble(ratingStr);
                if (rating < 0 || rating > 5) {
                    throw new NumberFormatException("Rating out of range");
                }
            } catch (NumberFormatException e) {
                LOGGER.warning("Invalid rating for trip " + tripId + ": " + ratingStr);
                request.setAttribute("error", "Invalid rating (must be between 0 and 5)");
                request.getRequestDispatcher("/ride.jsp").forward(request, response);
                return;
            }

            // Update trip status and rating
            List<String> tripLines = FileUtil.readAll(TRIPS_FILE);
            List<String> updatedTripLines = new ArrayList<>();
            boolean tripFound = false;
            for (String line : tripLines) {
                if (line.startsWith(tripId)) {
                    updatedTripLines.add(line + "|" + rating + "|COMPLETE");
                    tripFound = true;
                } else {
                    updatedTripLines.add(line);
                }
            }
            if (!tripFound) {
                LOGGER.warning("Trip ID not found: " + tripId);
                request.setAttribute("error", "Trip not found");
                request.getRequestDispatcher("/ride.jsp").forward(request, response);
                return;
            }
            FileUtil.overwriteAll(TRIPS_FILE, updatedTripLines);

            // Update driver's average rating
            List<String> driverLines = FileUtil.readAll(DRIVER_FILE);
            List<String> updatedDriverLines = new ArrayList<>();
            for (String line : driverLines) {
                if (line.startsWith(driverId)) {
                    Driver driver = Driver.fromLine(line);
                    List<String> allTrips = FileUtil.readAll(TRIPS_FILE);
                    int ratingCount = 0;
                    double totalRating = 0;
                    for (String trip : allTrips) {
                        String[] parts = trip.split("\\|");
                        if (parts.length > 6 && parts[2].equals(driverId)) {
                            ratingCount++;
                            totalRating += Double.parseDouble(parts[6]);
                        }
                    }
                    if (ratingCount > 0) {
                        driver.setRating(totalRating / ratingCount);
                    }
                    updatedDriverLines.add(driver.toLine());
                } else {
                    updatedDriverLines.add(line);
                }
            }
            FileUtil.overwriteAll(DRIVER_FILE, updatedDriverLines);
            DriverQueue.getInstance().returnDriver(driverId);
            LOGGER.info("Completed trip " + tripId + " for user " + user.getId() + ", redirecting to user dashboard");
            response.sendRedirect(request.getContextPath() + "/user/dashboard.jsp");
        }
    }
}