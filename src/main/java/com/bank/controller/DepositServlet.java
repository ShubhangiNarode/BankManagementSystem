package com.bank.controller;

import com.bank.dao.AccountDAO;
import com.bank.dao.TransactionDAO;
import com.bank.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/DepositServlet")
public class DepositServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");
        double amount = Double.parseDouble(request.getParameter("amount"));

        if (amount <= 0) {
            session.setAttribute("msg", "Invalid amount");
            session.setAttribute("msgType", "error");
            response.sendRedirect("deposit.jsp");
            return;
        }

        AccountDAO accountDAO = new AccountDAO();
        TransactionDAO transactionDAO = new TransactionDAO();

        // ✅ deposit (no return expected)
        accountDAO.deposit(user.getAccountNo(), amount);

        double updatedBalance = accountDAO.getBalance(user.getAccountNo());

        user.setBalance(updatedBalance);
        session.setAttribute("user", user);

        transactionDAO.addTransaction(
                user.getAccountNo(),
                "DEPOSIT",
                amount,
                updatedBalance
        );

        session.setAttribute("msg", "Amount deposited successfully");
        session.setAttribute("msgType", "success");
        response.sendRedirect("deposit.jsp");
    }
}
