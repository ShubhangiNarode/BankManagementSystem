package com.bank.controller;

import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.bank.dao.UserDAO;
import com.bank.model.User;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        User user = new User();
        user.setName(request.getParameter("name"));
        user.setEmail(request.getParameter("email"));
        user.setPassword(request.getParameter("password"));

        UserDAO dao = new UserDAO();
        boolean success = dao.registerUser(user);

        HttpSession session = request.getSession();

        if (success) {
            // ✅ SUCCESS MESSAGE
            session.setAttribute("msg", "Registration successful. Please login.");
            session.setAttribute("msgType", "success");

            // ✅ Redirect to login page
            response.sendRedirect("index.jsp");

        } else {
            // ❌ FAILURE MESSAGE
            session.setAttribute("msg", "Registration failed. Email may already exist.");
            session.setAttribute("msgType", "error");

            response.sendRedirect("register.jsp");
        }
    }
}
