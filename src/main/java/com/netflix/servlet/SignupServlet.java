package com.netflix.servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/signup")
public class SignupServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // check if user already exists
        if (UserDatabase.getUserByEmail(email) != null) {
            response.getWriter().println("<h2>User already exists! <a href='index.html'>Sign In</a></h2>");
        } else {
            // save user to memory
            User newUser = new User(name, email, password);
            UserDatabase.addUser(newUser);
            System.out.println("✅ User registered: " + email);
            response.sendRedirect("home.html"); // go to sign in page
        }
    }
}
