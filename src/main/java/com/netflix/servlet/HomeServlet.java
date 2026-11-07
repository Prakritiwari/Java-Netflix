package com.netflix.servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.RequestDispatcher;


@WebServlet("/home")
public class HomeServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set the response type to HTML
        response.setContentType("text/html");

        // Get the absolute path of your HTML file inside the webapp folder
        RequestDispatcher dispatcher = request.getRequestDispatcher("/index.html");

        // Forward the request to the static HTML file
        dispatcher.forward(request, response);
    }
}
