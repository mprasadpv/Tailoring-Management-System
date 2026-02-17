package com.tailoring.dao;

import java.sql.*;
import java.util.*;

import com.tailoring.model.CustomerReport;
import com.tailoring.util.DBUtil;

public class CustomerReportDAO {

    // 🔥 Fetch Full Customer Report
    public static List<CustomerReport> getAll() {

        List<CustomerReport> list = new ArrayList<>();
        
        String sql =
        	    "SELECT c.customer_id, c.customer_name, c.phone, " +
        	    "m.waist, m.hip, m.shoulder, m.sleeve_length, " +
        	    "o.order_id, o.order_date, o.delivery_date, o.total_price, " +
        	    "o.advance_paid, o.remaining_amount, o.order_status " +
        	    "FROM orders o " +
        	    "JOIN customer c ON c.customer_id = o.customer_id " +
        	    "LEFT JOIN measurement m ON m.measurement_id = ( " +
        	    "    SELECT MAX(measurement_id) FROM measurement " +
        	    "    WHERE customer_id = c.customer_id " +
        	    ")";


        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                CustomerReport cr = new CustomerReport();

                // Customer Details
                cr.setCustomerId(rs.getInt("customer_id"));
                cr.setName(rs.getString("customer_name"));
                cr.setPhone(rs.getString("phone"));

                // Measurement Details (Handle NULL safely)
                cr.setWaist(rs.getObject("waist") != null ? rs.getDouble("waist") : 0);
                cr.setHip(rs.getObject("hip") != null ? rs.getDouble("hip") : 0);
                cr.setShoulder(rs.getObject("shoulder") != null ? rs.getDouble("shoulder") : 0);
                cr.setSleeve(rs.getObject("sleeve_length") != null ? rs.getDouble("sleeve_length") : 0);

                // Order Details (Handle NULL safely)
                cr.setOrderId(rs.getInt("order_id"));
                cr.setOrderDate(rs.getString("order_date"));
                cr.setDeliveryDate(rs.getString("delivery_date"));
                cr.setTotalAmount(rs.getObject("total_price") != null ? rs.getDouble("total_price") : 0);
                cr.setAdvancePaid(rs.getObject("advance_paid") != null ? rs.getDouble("advance_paid") : 0);
                cr.setBalanceAmount(rs.getObject("remaining_amount") != null ? rs.getDouble("remaining_amount") : 0);
                cr.setStatus(rs.getString("order_status"));

                list.add(cr);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // 🔥 Update Order Status
    public static boolean updateStatus(int orderId, String status) {

        String sql = "UPDATE orders SET order_status=? WHERE order_id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, orderId);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

}
