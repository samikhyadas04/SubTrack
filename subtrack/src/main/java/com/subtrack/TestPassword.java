package com.subtrack;

import com.subtrack.util.PasswordUtil;

public class TestPassword {

    public static void main(String[] args) {

        String password = "Sam@123";

        // Generate password hash
        String hashedPassword = PasswordUtil.hashPassword(password);

        System.out.println("Hashed password: " + hashedPassword);

        // Verify correct password
        boolean correct = PasswordUtil.verifyPassword(
            "Sam@123", hashedPassword
        );

        // Verify incorrect password
        boolean incorrect = PasswordUtil.verifyPassword(
            "Wrong123", hashedPassword
        );

        System.out.println("Correct password: " + correct);
        System.out.println("Wrong password: " + incorrect);
    }
}