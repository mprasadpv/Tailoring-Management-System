package com.tailoring.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.tailoring.dao.CustomerDAO;
import com.tailoring.model.Customer;

@WebServlet("/CustomerServlet")
public class CustomerServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("adminEmail") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        String name = req.getParameter("name");
        String address = req.getParameter("address");
        String phone = req.getParameter("phone");

        Customer c = new Customer();
        c.setName(name);
        c.setAddress(address);
        c.setPhone(phone);

        boolean saved = CustomerDAO.save(c);

        if (saved)
            resp.sendRedirect("customer.jsp?success=1");
        else
            resp.sendRedirect("customer.jsp?error=1");
    }
}

