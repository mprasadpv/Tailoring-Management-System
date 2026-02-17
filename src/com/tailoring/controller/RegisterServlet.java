package com.tailoring.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

import com.tailoring.dao.AdminDAO;
import com.tailoring.model.Admin;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Admin admin = new Admin();
        admin.setName(req.getParameter("admin_name"));
        admin.setEmail(req.getParameter("email"));
        admin.setPassword(req.getParameter("password"));

        boolean success = AdminDAO.register(admin);

        if (success)
            resp.sendRedirect("login.jsp");
        else
            resp.sendRedirect("register.jsp?error=1");
    }
}
