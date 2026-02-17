package com.tailoring.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.tailoring.model.Measurement;
import com.tailoring.util.DBUtil;

public class MeasurementDAO {

    public static boolean save(Measurement m) {

        try (Connection con = DBUtil.getConnection()) {

            String sql =
                "INSERT INTO measurement(customer_id, chest, waist, hip, shoulder, sleeve_length) " +
                "VALUES (?, ?, ?, ?, ?, ?)";


            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, m.getCustomerId());

            ps.setDouble(2, m.getChest());
            ps.setDouble(3, m.getWaist());
            ps.setDouble(4, m.getHip());
            ps.setDouble(5, m.getShoulder());
            ps.setDouble(6, m.getSleeve());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
