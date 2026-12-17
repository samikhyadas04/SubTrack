package com.subtrack.service;

import com.subtrack.dao.UserDAO;
import com.subtrack.model.User;
import com.subtrack.util.PasswordUtil;

public class UserService {

    private UserDAO userDAO = new UserDAO();
public boolean registerUser(String name, String email, String password) {

    // Hash the plain-text password
    String hashedPassword = PasswordUtil.hashPassword(password);

    // Create User object
    User user = new User(0, name, email, hashedPassword);

    // Save user through DAO
    return userDAO.registerUser(user);
}
public User loginUser(String email, String password) {

    // Find user using email
    User user = userDAO.getUserByEmail(email);

    // Check whether user exists
    if (user == null) {
        return null;
    }

    // Verify entered password against stored hash
    boolean isValid = PasswordUtil.verifyPassword(
        password,
        user.getPasswordHash()
    );

    if (isValid) {
        return user;
    }

    return null;
}
}