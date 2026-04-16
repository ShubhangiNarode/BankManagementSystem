package com.bank.controller;

import com.bank.dao.AccountDAO;
import com.bank.model.User;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/WithdrawServlet")
public class WithdrawServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        User user = (User) session.getAttribute("user");

        double amount = Double.parseDouble(request.getParameter("amount"));

        // ✅ insufficient balance check
        if (amount > user.getBalance()) {
            request.setAttribute("msg", "Insufficient balance");
            request.setAttribute("msgType", "error");
            request.getRequestDispatcher("withdraw.jsp").forward(request, response);
            return;
        }

        // ✅ deduct only if valid
        AccountDAO dao = new AccountDAO();
        dao.withdraw(user.getAccountNo(), amount);

        user.setBalance(user.getBalance() - amount);
        session.setAttribute("user", user);

        request.setAttribute("msg", "Amount debited successfully");
        request.setAttribute("msgType", "success");
        request.getRequestDispatcher("withdraw.jsp").forward(request, response);
    }
}
