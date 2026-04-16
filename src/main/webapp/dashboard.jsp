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
    <title>Dashboard</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<jsp:include page="navbar.jsp"/>

<div class="page-container">
    <div class="card">
        
        <h2 style="text-align:center;">
            Welcome, <%= user.getName() %>
        </h2>

        <h3 style="text-align:center; margin-top: 15px;">
            Current Balance: ₹ <%= user.getBalance() %>
        </h3>

        <div class="dashboard-actions">
            <div class="action-card">
                <a href="deposit.jsp">Deposit</a>
            </div>
            <div class="action-card">
                <a href="withdraw.jsp">Withdraw</a>
            </div>
        </div>

    </div>
</div>

</body>
</html>
