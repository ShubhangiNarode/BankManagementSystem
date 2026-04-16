package com.bank.controller;

import com.bank.dao.UserDAO;
import com.bank.model.User;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();
        User user = dao.login(email, password);

        HttpSession session = request.getSession();

        if (user != null) {
            session.setAttribute("user", user);
            session.setAttribute("msg", "Login successful");
            session.setAttribute("msgType", "success");

            // ✅ redirect after login
            response.sendRedirect("dashboard.jsp");
        } else {
            session.setAttribute("msg", "Invalid email or password");
            session.setAttribute("msgType", "error");

            // ✅ back to login page
            response.sendRedirect("index.jsp");
        }
    }
}
