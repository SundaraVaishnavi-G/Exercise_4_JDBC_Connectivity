
package com.sportsmeet;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    public boolean signup(User user) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO athlete(username, password) VALUES (?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());

            int result = ps.executeUpdate();

            ps.close();
            con.close();

            return result > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean login(User user) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM athlete WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());

            ResultSet rs = ps.executeQuery();

            boolean result = rs.next();

            rs.close();
            ps.close();
            con.close();

            return result;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}

