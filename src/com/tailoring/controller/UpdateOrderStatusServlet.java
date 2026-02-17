package com.tailoring.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

import com.tailoring.dao.CustomerReportDAO;

@WebServlet("/UpdateOrderStatusServlet")
public class UpdateOrderStatusServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int orderId = Integer.parseInt(req.getParameter("order_id"));
        String status = req.getParameter("status");

        CustomerReportDAO.updateStatus(orderId, status);

        resp.sendRedirect("CustomerTableServlet");
    }
}
