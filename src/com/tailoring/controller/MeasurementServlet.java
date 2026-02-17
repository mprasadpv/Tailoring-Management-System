package com.tailoring.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.tailoring.dao.MeasurementDAO;
import com.tailoring.model.Measurement;

@WebServlet("/MeasurementServlet")
public class MeasurementServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Session check
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("adminEmail") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        Measurement m = new Measurement();
        m.setCustomerId(Integer.parseInt(req.getParameter("customer_id")));
        m.setChest(Double.parseDouble(req.getParameter("chest")));
        m.setWaist(Double.parseDouble(req.getParameter("waist")));
        m.setHip(Double.parseDouble(req.getParameter("hip")));
        m.setShoulder(Double.parseDouble(req.getParameter("shoulder")));
        m.setSleeve(Double.parseDouble(req.getParameter("sleeve_length")));

        boolean saved = MeasurementDAO.save(m);

        if (saved)
            resp.sendRedirect("measurement.jsp?success=1");
        else
            resp.sendRedirect("measurement.jsp?error=1");
    }
}
