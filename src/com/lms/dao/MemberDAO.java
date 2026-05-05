package com.lms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.lms.util.DBConnection;

public class MemberDAO {

    public void addMember(String name, String email) {
        String sql = "INSERT INTO members(name, email) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.executeUpdate();

            System.out.println("Member added successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
