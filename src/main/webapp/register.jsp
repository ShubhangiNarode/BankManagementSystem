<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Register</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="page-container">
    <div class="card">
        <h2>Create Account</h2>
        <% 
String msg = (String) request.getAttribute("msg");
if (msg == null) {
    msg = (String) session.getAttribute("msg");
    session.removeAttribute("msg");
}
String msgType = (String) request.getAttribute("msgType");
%>

<% if (msg != null) { %>
    <div class="<%= msgType %>"><%= msg %></div>
<% } %>
        

        <% if (request.getAttribute("error") != null) { %>
            <div class="msg-error"><%= request.getAttribute("error") %></div>
        <% } %>

        <% if (request.getAttribute("success") != null) { %>
            <div class="msg-success"><%= request.getAttribute("success") %></div>
        <% } %>

        <form action="RegisterServlet" method="post">
            <div class="input-group">
                <input type="text" name="name" placeholder="Name" required>
            </div>

            <div class="input-group">
                <input type="email" name="email" placeholder="Email" required>
            </div>

            <div class="input-group">
                <input type="password" name="password" placeholder="Password" required>
            </div>

            <button type="submit" class="btn">Register</button>
        </form>

        <p class="redirect-text">
            Already have an account? <a href="index.jsp">Login here</a>
        </p>
    </div>
</div>
</body>
</html>
