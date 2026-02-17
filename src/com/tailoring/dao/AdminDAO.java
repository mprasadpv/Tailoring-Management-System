package com.tailoring.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.tailoring.model.Admin;
import com.tailoring.util.DBUtil;

public class AdminDAO {

    public static boolean register(Admin admin) {
        try (Connection con = DBUtil.getConnection()) {

            String sql = "INSERT INTO admin(admin_name,email,password) VALUES (?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, admin.getName());
            ps.setString(2, admin.getEmail());
            ps.setString(3, admin.getPassword());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
