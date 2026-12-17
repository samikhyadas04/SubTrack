
package com.subtrack.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.subtrack.config.DBConnection;
import com.subtrack.model.Bill;

public class BillDAO {

    // CREATE
    public boolean addBill(Bill bill) {

        String sql = "INSERT INTO bills "
                + "(user_id, bill_name, category, amount, billing_cycle, due_date, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setInt(1, bill.getUserId());
            pstmt.setString(2, bill.getBillName());
            pstmt.setString(3, bill.getCategory());
            pstmt.setBigDecimal(4, bill.getAmount());
            pstmt.setString(5, bill.getBillingCycle());
            pstmt.setDate(6, java.sql.Date.valueOf(bill.getDueDate()));
            pstmt.setString(7, bill.getStatus());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // READ
    public List<Bill> getBillsByUserId(int userId) {

        List<Bill> bills = new ArrayList<>();

        String sql = "SELECT * FROM bills WHERE user_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setInt(1, userId);

            try (ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {

                    Bill bill = new Bill(
                        rs.getInt("id"),
                        rs.getInt("user_id"),
                        rs.getString("bill_name"),
                        rs.getString("category"),
                        rs.getBigDecimal("amount"),
                        rs.getString("billing_cycle"),
                        rs.getDate("due_date").toLocalDate(),
                        rs.getString("status")
                    );

                    bills.add(bill);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return bills;
    }

    // UPDATE
    public boolean updateBill(Bill bill) {

        String sql = "UPDATE bills SET "
                + "bill_name = ?, category = ?, amount = ?, "
                + "billing_cycle = ?, due_date = ?, status = ? "
                + "WHERE id = ? AND user_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setString(1, bill.getBillName());
            pstmt.setString(2, bill.getCategory());
            pstmt.setBigDecimal(3, bill.getAmount());
            pstmt.setString(4, bill.getBillingCycle());
            pstmt.setDate(5, java.sql.Date.valueOf(bill.getDueDate()));
            pstmt.setString(6, bill.getStatus());
            pstmt.setInt(7, bill.getId());
            pstmt.setInt(8, bill.getUserId());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE
    public boolean deleteBill(int billId, int userId) {

        String sql = "DELETE FROM bills WHERE id = ? AND user_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setInt(1, billId);
            pstmt.setInt(2, userId);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
