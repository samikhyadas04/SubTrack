
package com.subtrack.controller;

import com.subtrack.model.User;
import com.subtrack.service.UserService;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    private UserService userService = new UserService();

    @FXML
    public void initialize() {
        System.out.println("Login screen loaded successfully!");
    }

    @FXML
    private void handleLogin() {

        String email = emailField.getText().trim();
        String password = passwordField.getText();

        if (email.isEmpty() || password.isEmpty()) {
            messageLabel.setText("Please enter email and password.");
            return;
        }

        User user = userService.loginUser(email, password);

        if (user != null) {
    try {
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/fxml/dashboard.fxml")
        );

        Parent root = loader.load();

        DashboardController controller = loader.getController();
        controller.setUser(user);

        Stage stage = (Stage) emailField.getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setTitle("SubTrack - Dashboard");

        System.out.println("Logged-in User ID: " + user.getId());
} catch (Exception e) {
    e.printStackTrace();
    messageLabel.setText(
        "Error: " + e.getClass().getSimpleName()
        + " - " + e.getMessage()
    );
}
} else {
            messageLabel.setText("Invalid email or password.");
        }
    }
    @FXML
private void handleRegister() {

    try {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/fxml/register.fxml"));

        Parent root = loader.load();

        Stage stage = (Stage) emailField.getScene().getWindow();

        stage.setScene(new Scene(root));
        stage.setTitle("SubTrack - Register");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}
