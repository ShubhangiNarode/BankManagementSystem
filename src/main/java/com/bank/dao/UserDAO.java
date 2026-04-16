package com.bank.dao;

import java.sql.*;
import com.bank.model.User;
import com.bank.util.DBConnection;

public class UserDAO {

    // REGISTER
    public boolean registerUser(User user) {
        String sql = "INSERT INTO users(name, email, password, balance) VALUES(?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setDouble(4, 0);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // LOGIN
    public User login(String email, String password) {
        String sql = "SELECT * FROM users WHERE email=? AND password=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                User u = new User();
                u.setAccountNo(rs.getInt("account_no"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                u.setBalance(rs.getDouble("balance"));
                return u;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // UPDATE BALANCE
    public boolean updateBalance(int accNo, double balance) {
        String sql = "UPDATE users SET balance=? WHERE account_no=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, balance);
            ps.setInt(2, accNo);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
