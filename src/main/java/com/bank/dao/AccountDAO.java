package com.bank.dao;

import java.sql.*;
import com.bank.util.DBConnection;

public class AccountDAO {

    // DEPOSIT
    public boolean deposit(int accNo, double amount) {
        String sql = "UPDATE users SET balance = balance + ? WHERE account_no=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setInt(2, accNo);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // WITHDRAW (WITH BALANCE CHECK)
    public boolean withdraw(int accNo, double amount) {
        try (Connection conn = DBConnection.getConnection()) {

            // check balance
            String checkSql = "SELECT balance FROM users WHERE account_no=?";
            PreparedStatement ps1 = conn.prepareStatement(checkSql);
            ps1.setInt(1, accNo);
            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {
                double balance = rs.getDouble("balance");

                if (amount > balance) {
                    return false; // insufficient balance
                }
            }

            String sql = "UPDATE users SET balance = balance - ? WHERE account_no=?";
            PreparedStatement ps2 = conn.prepareStatement(sql);
            ps2.setDouble(1, amount);
            ps2.setInt(2, accNo);

            return ps2.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // GET BALANCE
    public double getBalance(int accNo) {
        String sql = "SELECT balance FROM users WHERE account_no=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, accNo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("balance");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}
