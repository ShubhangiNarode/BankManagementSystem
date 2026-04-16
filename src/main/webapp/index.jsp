<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<div class="page-container">
    <div class="card">
        <h2>Login</h2>

        <!-- SESSION MESSAGE -->
        <%
            String msg = (String) session.getAttribute("msg");
            String msgType = (String) session.getAttribute("msgType");

            if (msg != null) {
        %>
            <div class="<%= msgType %>">
                <%= msg %>
            </div>
        <%
                session.removeAttribute("msg");
                session.removeAttribute("msgType");
            }
        %>

        <form method="post" action="LoginServlet">
            <input type="email" name="email" required placeholder="Email">
            <input type="password" name="password" required placeholder="Password">
            <button type="submit">Login</button>
        </form>

        <div style="text-align:center; margin-top:10px;">
            <a href="register.jsp">Create Account</a>
        </div>
    </div>
</div>

</body>
</html>
