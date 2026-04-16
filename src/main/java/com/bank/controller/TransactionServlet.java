package com.bank.controller;

import com.bank.dao.TransactionDAO;
import com.bank.model.Transaction;
import com.bank.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/TransactionServlet")
public class TransactionServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        TransactionDAO dao = new TransactionDAO();
        List<Transaction> transactions =
                dao.getTransactions(user.getAccountNo());

        req.setAttribute("transactions", transactions);
        req.getRequestDispatcher("transactions.jsp")
           .forward(req, resp);
    }
}
