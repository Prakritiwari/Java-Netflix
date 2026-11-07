<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>NETFLIX</title>
<link rel="stylesheet" href="style.css">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css"/>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css"/>
</head>
<body>

<div class="container">
    <div class="name">NETFLIX</div>
    <div class="combine"></div>
    <div class="lang">
        <select lang="English">
            <option value="English">English</option>
            <option value="Hindi">Hindi</option>
        </select>
    </div>

    <form action="auth" method="post">
        <input type="hidden" name="action" value="signout">
        <button id="authBtn">Sign out</button>
    </form>
</div>

<div class="msg">
    <p id="offer">Unlimited movies, TV shows and more</p>
    <p id="price">Starts at ₹149. Cancel anytime.</p>
</div>

<button class="finish">Finish Sign Up &gt</button>

<section class="trending">
    <h2>TRENDING</h2>
    <div class="images">
        <% 
            String[] movies = (String[]) request.getAttribute("movies");
            for(String movie : movies) { 
        %>
            <img src="<%= movie %>" alt="Movie">
        <% } %>
    </div>
</section>

<section class="reasons">
    <h3>REASONS TO JOIN</h3>
    <!-- Keep your info sections same, static content is fine -->
</section>

<h5>FREQUENTLY ASKED QUESTIONS</h5>
<div class="Faq">
    <% 
        String[] faqs = (String[]) request.getAttribute("faqs");
        for(String faq : faqs) { 
    %>
        <div class="Q"><p><%= faq %></p><i class="bi bi-plus"></i></div>
    <% } %>
</div>

<button class="finish">Finish Sign Up &gt</button>

<footer class="footer">
    <p>Questions? Call <a href="#">000-800-919-1694</a></p>
    <div class="footer-links">
        <!-- Footer links same as your CSS/HTML -->
    </div>
    <p class="footer-region">Netflix India</p>
</footer>

</body>
</html>
