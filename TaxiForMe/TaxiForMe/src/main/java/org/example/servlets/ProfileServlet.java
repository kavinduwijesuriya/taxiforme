package org.example.servlets;

import org.example.model.*;
import org.example.util.DriverQueue;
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

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {
    private static final Logger LOGGER = Logger.getLogger(ProfileServlet.class.getName());

    @Override
    public void init() throws ServletException {
        FileUtil.setServletContext(getServletContext());
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/profile.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String role = (String) request.getSession().getAttribute("role");
        String id = request.getParameter("id");
        String action = request.getParameter("action");
        String file = role + ".txt";

        // ==================== USER RELATED OPERATIONS ====================
        if ("user".equals(role)) {
            if ("delete".equals(action)) {
                try {
                    List<String> lines = FileUtil.readAll(file);
                    List<String> updatedLines = new ArrayList<>();
                    for (String line : lines) {
                        String[] parts = line.split("\\|");
                        if (!parts[0].equals(id)) {
                            updatedLines.add(line);
                        } else {
                            LOGGER.info("Deleting user with ID: " + id);
                        }
                    }
                    FileUtil.overwriteAll(file, updatedLines);
                    request.getSession().invalidate();
                    response.sendRedirect("login.jsp?message=Account+deleted+successfully");
                } catch (IOException e) {
                    LOGGER.severe("Error deleting user: " + e.getMessage());
                    request.setAttribute("error", "Failed to delete account");
                    request.getRequestDispatcher("/profile.jsp").forward(request, response);
                }
            } else if ("update".equals(action)) {
                String name = request.getParameter("name");
                String email = request.getParameter("email");
                List<String> lines = FileUtil.readAll(file);
                List<String> updatedLines = new ArrayList<>();

                for (String line : lines) {
                    String[] parts = line.split("\\|");
                    if (parts[0].equals(id)) {
                        User user = User.fromLine(line);
                        user.setName(name);
                        user.setEmail(email);
                        updatedLines.add(user.toLine());
                    } else {
                        updatedLines.add(line);
                    }
                }
                FileUtil.overwriteAll(file, updatedLines);
                response.sendRedirect("user/dashboard.jsp?message=Profile+updated+successfully");
            }
        }
        // ==================== END USER RELATED OPERATIONS ====================

        // ==================== DRIVER RELATED OPERATIONS ====================
        else if ("driver".equals(role)) {
            if ("delete".equals(action)) {
                try {
                    List<String> lines = FileUtil.readAll(file);
                    List<String> updatedLines = new ArrayList<>();
                    for (String line : lines) {
                        String[] parts = line.split("\\|");
                        if (!parts[0].equals(id)) {
                            updatedLines.add(line);
                        } else {
                            LOGGER.info("Deleting driver with ID: " + id);
                        }
                    }
                    FileUtil.overwriteAll(file, updatedLines);
                    DriverQueue.getInstance().removeDriver(id);
                    request.getSession().invalidate();
                    response.sendRedirect("login.jsp?message=Account+deleted+successfully");
                } catch (IOException e) {
                    LOGGER.severe("Error deleting driver: " + e.getMessage());
                    request.setAttribute("error", "Failed to delete account");
                    request.getRequestDispatcher("/profile.jsp").forward(request, response);
                }
            } else if ("update".equals(action)) {
                String name = request.getParameter("name");
                String email = request.getParameter("email");
                List<String> lines = FileUtil.readAll(file);
                List<String> updatedLines = new ArrayList<>();

                for (String line : lines) {
                    String[] parts = line.split("\\|");
                    if (parts[0].equals(id)) {
                        Driver driver = Driver.fromLine(line);
                        driver.setName(name);
                        driver.setEmail(email);
                        updatedLines.add(driver.toLine());
                    } else {
                        updatedLines.add(line);
                    }
                }
                FileUtil.overwriteAll(file, updatedLines);
                response.sendRedirect("driver/dashboard.jsp?message=Profile+updated+successfully");
            }
        }
        // ==================== END DRIVER RELATED OPERATIONS ====================

        // ==================== ADMIN RELATED OPERATIONS ====================
        else if ("admin".equals(role) && "update".equals(action)) {
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            List<String> lines = FileUtil.readAll(file);
            List<String> updatedLines = new ArrayList<>();

            for (String line : lines) {
                String[] parts = line.split("\\|");
                if (parts[0].equals(id)) {
                    Admin admin = Admin.fromLine(line);
                    admin.setName(name);
                    admin.setEmail(email);
                    updatedLines.add(admin.toLine());
                } else {
                    updatedLines.add(line);
                }
            }
            FileUtil.overwriteAll(file, updatedLines);
            response.sendRedirect("admin/dashboard.jsp?message=Profile+updated+successfully");
        }
        // ==================== END ADMIN RELATED OPERATIONS ====================
    }
}