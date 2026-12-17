package com.subtrack;

import com.subtrack.service.UserService;
import com.subtrack.model.User;

public class TestUserService {

    public static void main(String[] args) {

        UserService userService = new UserService();

        // Registration
        boolean registered = userService.registerUser(
            "Sam",
            "sam_test2@example.com",
            "Test@123"
        );

        System.out.println("Registration: " + registered);

        // Login with correct password
        User user = userService.loginUser(
            "sam_test2@example.com",
            "Test@123"
        );

        System.out.println("Correct login: " + (user != null));

        // Login with incorrect password
        User wrongUser = userService.loginUser(
            "sam_test2@example.com",
            "Wrong@123"
        );

        System.out.println("Wrong login: " + (wrongUser != null));
    }
}