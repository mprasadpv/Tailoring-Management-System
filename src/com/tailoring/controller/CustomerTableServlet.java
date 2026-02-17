package com.tailoring.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

import com.tailoring.dao.CustomerReportDAO;
import com.tailoring.model.CustomerReport;

@WebServlet("/CustomerTableServlet")
public class CustomerTableServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("adminEmail") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        List<CustomerReport> list = CustomerReportDAO.getAll();
        req.setAttribute("customerList", list);

        req.getRequestDispatcher("customerTable.jsp").forward(req, resp);
    }
}
