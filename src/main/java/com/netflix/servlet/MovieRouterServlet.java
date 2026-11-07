package com.netflix.servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/movie")
public class MovieRouterServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String movieName = request.getParameter("name");

        if (movieName == null || movieName.isEmpty()) {
            response.sendRedirect("home.jsp");
            return;
        }

        // Map valid movie names to actual HTML pages
        switch (movieName.toLowerCase()) {
            case "moneyheist":
                response.sendRedirect("moneyheist.html");
                break;
            case "squidgame":
                response.sendRedirect("squidgame.html");
                break;
            case "silence":
                response.sendRedirect("silence.html");
                break;
            case "atlas":
                response.sendRedirect("atlas.html");
                break;
            case "away":
                response.sendRedirect("away.html");
                break;
            case "didhedoit":
                response.sendRedirect("didhedoit.html");
                break;
            case "lapaataladies":
                response.sendRedirect("lapaataladies.html");
                break;
            case "gne":
                response.sendRedirect("GnE.html");
                break;
            case "witchers":
                response.sendRedirect("witchers.html");
                break;
            case "adolescence":
                response.sendRedirect("adolescence.html");
                break;
            default:
                response.getWriter().println("<h2>❌ Movie not found</h2>");
        }
    }
}
