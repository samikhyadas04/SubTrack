
package com.subtrack.controller;

import com.subtrack.service.UserService;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class RegisterController {

    @FXML
    private TextField nameField;

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private PasswordField confirmPasswordField;

    @FXML
    private Label messageLabel;

    private final UserService userService = new UserService();

    @FXML
    private void handleRegister() {

        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();

        if (name.isEmpty() || email.isEmpty()
                || password.isEmpty() || confirmPassword.isEmpty()) {

            messageLabel.setText("Please fill all fields.");
            return;
        }

        if (!password.equals(confirmPassword)) {
            messageLabel.setText("Passwords do not match.");
            return;
        }

        boolean registered =
                userService.registerUser(name, email, password);

        if (registered) {
            messageLabel.setStyle("-fx-text-fill: green;");
            messageLabel.setText("Account created successfully!");

            try {
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/fxml/login.fxml"));

                Parent root = loader.load();

                Stage stage = (Stage) nameField.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setTitle("SubTrack - Login");

            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {
            messageLabel.setStyle("-fx-text-fill: red;");
            messageLabel.setText(
                    "Registration failed. Email may already exist.");
        }
    }

    @FXML
    private void handleLogin() {

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/login.fxml"));

            Parent root = loader.load();

            Stage stage = (Stage) nameField.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("SubTrack - Login");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
