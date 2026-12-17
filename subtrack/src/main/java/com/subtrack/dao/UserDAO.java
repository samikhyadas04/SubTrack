
package com.subtrack.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import com.subtrack.config.DBConnection;
import com.subtrack.model.User;


public class UserDAO {

    public boolean registerUser(User user) {

        String sql = "INSERT INTO users (name, email, password_hash) VALUES (?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(sql)) {

            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getEmail());
            pstmt.setString(3, user.getPasswordHash());

            int rowsInserted = pstmt.executeUpdate();

            return rowsInserted > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public User getUserByEmail(String email) {

    String sql = "SELECT * FROM users WHERE email = ?";

    try (Connection connection = DBConnection.getConnection();
         PreparedStatement pstmt = connection.prepareStatement(sql)) {

        pstmt.setString(1, email);

        ResultSet rs = pstmt.executeQuery();

        if (rs.next()) {

            User user = new User(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("password_hash")
            );

            return user;
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}
}
