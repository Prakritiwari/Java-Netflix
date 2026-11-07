package com.netflix.servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/signin")
public class SigninServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        User existingUser = UserDatabase.getUserByEmail(email);

        if (existingUser != null && existingUser.getPassword().equals(password)) {
            System.out.println("✅ Login success: " + email);
            response.sendRedirect("home.html");
        } else {
            response.getWriter().println("<h2>❌ Invalid credentials! <a href='index.html'>Try again</a></h2>");
        }
    }
}
