<%@ page contentType="text/html;charset=UTF-8" %>
<jsp:include page="navbar.jsp"/>
<html>
<head>
    <title>Transactions</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="page-container">
    <div class="card">
        <h2>Transaction History</h2>
        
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
        

        <table width="100%" border="1" cellpadding="8">
            <tr>
                <th>Type</th>
                <th>Amount</th>
                <th>Balance After</th>
            </tr>
            <c:forEach var="t" items="${transactions}">
                <tr>
                    <td>${t.type}</td>
                    <td>₹ ${t.amount}</td>
                    <td>₹ ${t.balanceAfter}</td>
                </tr>
            </c:forEach>
        </table>
    </div>
</div>
</body>
</html>
