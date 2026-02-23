package org.example.servlets;

import org.example.model.*;
import org.example.util.FileUtil;
import org.example.util.DriverQueue;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@WebServlet("/auth")
public class AuthServlet extends HttpServlet {
    @Override
    public void init() throws ServletException {
        FileUtil.setServletContext(getServletContext());
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        String role = request.getParameter("role");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if ("register".equals(action)) {
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String id = UUID.randomUUID().toString();
            String file = role + ".txt";
            System.out.println("Registering user: role=" + role + ", username=" + username + ", file=" + file);

            if ("user".equals(role)) {
                User user = new User(id, username, password, name, email);
                FileUtil.appendLine(file, user.toLine());
            } else if ("driver".equals(role)) {
                Driver driver = new Driver(id, username, password, name, email, 0.0);
                FileUtil.appendLine(file, driver.toLine());
                DriverQueue.getInstance().returnDriver(id);
            } else if ("admin".equals(role)) {
                Admin admin = new Admin(id, username, password, name, email); // Added email parameter
                FileUtil.appendLine(file, admin.toLine());
            }
            response.sendRedirect("login.jsp?message=Registration+successful");
        } else if ("login".equals(action)) {
            String file = role + ".txt";
            List<String> lines = FileUtil.readAll(file);
            for (String line : lines) {
                String[] parts = line.split("\\|");
                if (parts[1].equals(username) && parts[2].equals(password)) {
                    HttpSession session = request.getSession();
                    session.setAttribute("role", role);
                    if ("user".equals(role)) {
                        session.setAttribute("user", User.fromLine(line));
                        response.sendRedirect("user/dashboard.jsp");
                    } else if ("driver".equals(role)) {
                        session.setAttribute("user", Driver.fromLine(line));
                        response.sendRedirect("driver/dashboard.jsp");
                    } else if ("admin".equals(role)) {
                        session.setAttribute("user", Admin.fromLine(line));
                        response.sendRedirect("admin/dashboard.jsp");
                    }
                    return;
                }
            }
            response.sendRedirect("login.jsp?error=Invalid+credentials");
        }
    }
}