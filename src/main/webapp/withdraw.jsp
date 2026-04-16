<%@ page import="com.bank.model.User" %>
<%@ page contentType="text/html; charset=UTF-8" %>

<%
User user = (User) session.getAttribute("user");
if (user == null) {
    response.sendRedirect("index.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
    <title>Withdraw</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<jsp:include page="navbar.jsp"/>

<div class="page-container">
    <div class="card">
        <h2>Withdraw Amount</h2>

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

        <form method="post" action="WithdrawServlet">
            <input type="number" name="amount" required placeholder="Enter amount">
            <button type="submit">Withdraw</button>
        </form>
    </div>
</div>

</body>
</html>
