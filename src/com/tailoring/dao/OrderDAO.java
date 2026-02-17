package com.tailoring.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.tailoring.model.Order;
import com.tailoring.util.DBUtil;

public class OrderDAO {

	public static boolean save(Order o) {

	    try (Connection con = DBUtil.getConnection()) {

	        String sql =
	            "INSERT INTO orders(customer_id, order_date, delivery_date, total_price, " +
	            "advance_paid, remaining_amount, order_status) " +
	            "VALUES (?, ?, ?, ?, ?, ?, ?)";

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setInt(1, o.getCustomerId());
	        ps.setString(2, o.getOrderDate());
	        ps.setString(3, o.getDeliveryDate());
	        ps.setDouble(4, o.getTotalPrice());
	        ps.setDouble(5, o.getAdvancePaid());
	        ps.setDouble(6, o.getBalance());
	        ps.setString(7, o.getStatus());

	        return ps.executeUpdate() > 0;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	}
}
