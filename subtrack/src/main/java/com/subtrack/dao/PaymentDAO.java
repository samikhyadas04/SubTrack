
package com.subtrack.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import com.subtrack.config.DBConnection;
import com.subtrack.model.Payment;

public class PaymentDAO {

    // 1. ADD PAYMENT
    public boolean addPayment(Payment payment) {

        String sql = "INSERT INTO payments "
                + "(user_id, subscription_id, bill_id, amount, "
                + "payment_date, payment_method, payment_status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, payment.getUserId());

            if (payment.getSubscriptionId() == null) {
                ps.setNull(2, java.sql.Types.INTEGER);
            } else {
                ps.setInt(2, payment.getSubscriptionId());
            }

            if (payment.getBillId() == null) {
                ps.setNull(3, java.sql.Types.INTEGER);
            } else {
                ps.setInt(3, payment.getBillId());
            }

            ps.setBigDecimal(4, payment.getAmount());
            ps.setDate(5, Date.valueOf(payment.getPaymentDate()));
            ps.setString(6, payment.getPaymentMethod());
            ps.setString(7, payment.getPaymentStatus());

            int rowsInserted = ps.executeUpdate();

            return rowsInserted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 2. GET PAYMENTS BY USER ID
    public List<Payment> getPaymentsByUserId(int userId) {

        List<Payment> payments = new ArrayList<>();

        String sql = "SELECT * FROM payments WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Payment payment = new Payment(
                        rs.getInt("id"),
                        rs.getInt("user_id"),
                        (Integer) rs.getObject("subscription_id"),
                        (Integer) rs.getObject("bill_id"),
                        rs.getBigDecimal("amount"),
                        rs.getDate("payment_date").toLocalDate(),
                        rs.getString("payment_method"),
                        rs.getString("payment_status")
                    );

                    payments.add(payment);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return payments;
    }

    // 3. UPDATE PAYMENT
    public boolean updatePayment(Payment payment) {

        String sql = "UPDATE payments SET "
                + "subscription_id = ?, bill_id = ?, amount = ?, "
                + "payment_date = ?, payment_method = ?, "
                + "payment_status = ? "
                + "WHERE id = ? AND user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (payment.getSubscriptionId() == null) {
                ps.setNull(1, java.sql.Types.INTEGER);
            } else {
                ps.setInt(1, payment.getSubscriptionId());
            }

            if (payment.getBillId() == null) {
                ps.setNull(2, java.sql.Types.INTEGER);
            } else {
                ps.setInt(2, payment.getBillId());
            }

            ps.setBigDecimal(3, payment.getAmount());
            ps.setDate(4, Date.valueOf(payment.getPaymentDate()));
            ps.setString(5, payment.getPaymentMethod());
            ps.setString(6, payment.getPaymentStatus());
            ps.setInt(7, payment.getId());
            ps.setInt(8, payment.getUserId());

            int rowsUpdated = ps.executeUpdate();

            return rowsUpdated > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 4. DELETE PAYMENT
    public boolean deletePayment(int paymentId, int userId) {

        String sql = "DELETE FROM payments WHERE id = ? AND user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, paymentId);
            ps.setInt(2, userId);

            int rowsDeleted = ps.executeUpdate();

            return rowsDeleted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
