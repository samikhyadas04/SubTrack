package com.subtrack;

import com.subtrack.dao.UserDAO;
import com.subtrack.model.User;

public class TestUserDAO {

    public static void main(String[] args) {

        UserDAO userDAO = new UserDAO();

        User user = userDAO.getUserByEmail("sam@example.com");

        if (user != null) {
            System.out.println("User found!");
            System.out.println("ID: " + user.getId());
            System.out.println("Name: " + user.getName());
            System.out.println("Email: " + user.getEmail());
        } else {
            System.out.println("User not found!");
        }
    }
}