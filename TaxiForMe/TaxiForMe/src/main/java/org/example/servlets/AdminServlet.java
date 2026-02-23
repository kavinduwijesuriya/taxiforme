package org.example.servlets;

import org.example.model.Driver;
import org.example.util.FileUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    private static final Logger LOGGER = Logger.getLogger(AdminServlet.class.getName());

    @Override
    public void init() throws ServletException {
        FileUtil.setServletContext(getServletContext());
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("sortDrivers".equals(action)) {
            List<Driver> drivers = new ArrayList<>();
            for (String line : FileUtil.readAll("driver.txt")) {
                drivers.add(Driver.fromLine(line));
            }
            for (int i = 0; i < drivers.size(); i++) {
                for (int j = 0; j < drivers.size() - i - 1; j++) {
                    if (drivers.get(j).getRating() < drivers.get(j + 1).getRating()) {
                        Driver temp = drivers.get(j);
                        drivers.set(j, drivers.get(j + 1));
                        drivers.set(j + 1, temp);
                    }
                }
            }
            request.setAttribute("sortedDrivers", drivers);
            request.getRequestDispatcher("/admin/dashboard.jsp").forward(request, response);
        } else {
            request.getRequestDispatcher("/admin/dashboard.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("deleteUser".equals(action)) {
            String id = request.getParameter("id");
            String role = request.getParameter("role");
            String file = role + ".txt";
            LOGGER.info("Attempting to delete " + role + " with ID: " + id);
            try {
                List<String> lines = FileUtil.readAll(file);
                LOGGER.info("Read " + lines.size() + " lines from " + file);
                List<String> updatedLines = new ArrayList<>();
                for (String line : lines) {
                    String[] parts = line.split("\\|");
                    if (parts.length > 0 && !parts[0].trim().equals(id)) {
                        updatedLines.add(line);
                    } else {
                        LOGGER.info("Found and removing line: " + line);
                    }
                }
                LOGGER.info("Writing " + updatedLines.size() + " lines back to " + file);
                FileUtil.overwriteAll(file, updatedLines);
                response.sendRedirect("admin/dashboard.jsp");
            } catch (IOException e) {
                LOGGER.severe("Error deleting user: " + e.getMessage());
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Failed to delete user");
            }
        } else {
            doGet(request, response);
        }
    }
}