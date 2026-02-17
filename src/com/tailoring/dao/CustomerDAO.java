package com.tailoring.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.tailoring.model.Customer;
import com.tailoring.util.DBUtil;

public class CustomerDAO {

    public static boolean save(Customer c) {

        try (Connection con = DBUtil.getConnection()) {

            String sql = "INSERT INTO customer(customer_name, address, phone) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, c.getName());
            ps.setString(2, c.getAddress());
            ps.setString(3, c.getPhone());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
