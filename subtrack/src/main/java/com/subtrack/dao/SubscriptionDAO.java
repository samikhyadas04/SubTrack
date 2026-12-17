
package com.subtrack.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.subtrack.config.DBConnection;
import com.subtrack.model.Subscription;

public class SubscriptionDAO {

    // ADD SUBSCRIPTION
    public boolean addSubscription(Subscription subscription) {

        String sql = "INSERT INTO subscriptions "
                + "(user_id, name, amount, billing_cycle, start_date, next_due_date, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setInt(1, subscription.getUserId());
            pstmt.setString(2, subscription.getName());
            pstmt.setBigDecimal(3, subscription.getAmount());
            pstmt.setString(4, subscription.getBillingCycle());
            pstmt.setDate(5, java.sql.Date.valueOf(subscription.getStartDate()));
            pstmt.setDate(6, java.sql.Date.valueOf(subscription.getNextDueDate()));
            pstmt.setString(7, subscription.getStatus());

            int rowsInserted = pstmt.executeUpdate();

            return rowsInserted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // GET SUBSCRIPTIONS BY USER ID
    public List<Subscription> getSubscriptionsByUserId(int userId) {

        List<Subscription> subscriptions = new ArrayList<>();

        String sql = "SELECT * FROM subscriptions WHERE user_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setInt(1, userId);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                Subscription subscription = new Subscription(
                    rs.getInt("id"),
                    rs.getInt("user_id"),
                    rs.getString("name"),
                    rs.getBigDecimal("amount"),
                    rs.getString("billing_cycle"),
                    rs.getDate("start_date").toLocalDate(),
                    rs.getDate("next_due_date").toLocalDate(),
                    rs.getString("status")
                );

                subscriptions.add(subscription);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return subscriptions;
    }

    public boolean updateSubscription(Subscription subscription) {

    String sql = "UPDATE subscriptions SET "
            + "name = ?, amount = ?, billing_cycle = ?, "
            + "start_date = ?, next_due_date = ?, status = ? "
            + "WHERE id = ? AND user_id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement pstmt = connection.prepareStatement(sql)) {

        pstmt.setString(1, subscription.getName());
        pstmt.setBigDecimal(2, subscription.getAmount());
        pstmt.setString(3, subscription.getBillingCycle());
        pstmt.setDate(4, java.sql.Date.valueOf(subscription.getStartDate()));
        pstmt.setDate(5, java.sql.Date.valueOf(subscription.getNextDueDate()));
        pstmt.setString(6, subscription.getStatus());
        pstmt.setInt(7, subscription.getId());
        pstmt.setInt(8, subscription.getUserId());

        int rowsUpdated = pstmt.executeUpdate();

        return rowsUpdated > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
public boolean deleteSubscription(int subscriptionId, int userId) {

    String sql = "DELETE FROM subscriptions WHERE id = ? AND user_id = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement pstmt = connection.prepareStatement(sql)) {

        pstmt.setInt(1, subscriptionId);
        pstmt.setInt(2, userId);

        int rowsDeleted = pstmt.executeUpdate();

        return rowsDeleted > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
}
