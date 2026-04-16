package com.bank.controller;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }

        HttpSession newSession = request.getSession();
        newSession.setAttribute("msg", "Logged out successfully");
        newSession.setAttribute("msgType", "success");

        response.sendRedirect("index.jsp");
    }
}
