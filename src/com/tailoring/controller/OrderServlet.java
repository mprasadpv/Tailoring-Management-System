package com.tailoring.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.time.LocalDate;

import com.tailoring.dao.OrderDAO;
import com.tailoring.model.Order;

@WebServlet("/OrderServlet")
public class OrderServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Session check
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("adminEmail") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }
        
        int customerId = Integer.parseInt(req.getParameter("customer_id"));
        double total = Double.parseDouble(req.getParameter("total_price"));
        double advance = Double.parseDouble(req.getParameter("advance_paid"));

        if (advance > total) {
            resp.sendRedirect("order.jsp?error=invalid");
            return;
        }

        double balance = total - advance;

        Order o = new Order();
        o.setCustomerId(customerId);
        o.setOrderDate(req.getParameter("order_date"));
        o.setDeliveryDate(req.getParameter("delivery_date"));
        o.setTotalPrice(total);
        o.setAdvancePaid(advance);
        o.setBalance(balance);
        o.setStatus(req.getParameter("order_status"));

        boolean saved = OrderDAO.save(o);

        if (saved)
            resp.sendRedirect("order.jsp?success=1");
        else
            resp.sendRedirect("order.jsp?error=1");
    }
}
