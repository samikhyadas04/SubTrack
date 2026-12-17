
package com.subtrack.controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.subtrack.model.Subscription;
import com.subtrack.model.User;
import com.subtrack.service.SubscriptionService;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class SubscriptionController {

    @FXML
    private TableView<Subscription> subscriptionTable;

    @FXML
    private TableColumn<Subscription, String> nameColumn;

    @FXML
    private TableColumn<Subscription, BigDecimal> amountColumn;

    @FXML
    private TableColumn<Subscription, String> cycleColumn;

    @FXML
    private TableColumn<Subscription, LocalDate> startDateColumn;

    @FXML
    private TableColumn<Subscription, LocalDate> dueDateColumn;

    @FXML
    private TableColumn<Subscription, String> statusColumn;

    private final SubscriptionService subscriptionService =
            new SubscriptionService();

    private User loggedInUser;

    @FXML
    public void initialize() {

        nameColumn.setCellValueFactory(
                new PropertyValueFactory<>("name"));

        amountColumn.setCellValueFactory(
                new PropertyValueFactory<>("amount"));

        cycleColumn.setCellValueFactory(
                new PropertyValueFactory<>("billingCycle"));

        startDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("startDate"));

        dueDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("nextDueDate"));

        statusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status"));
    }

    // Receive the logged-in user
    public void setUser(User user) {

        this.loggedInUser = user;
        loadSubscriptions();
    }

    // Load subscriptions belonging to this user
    private void loadSubscriptions() {

        if (loggedInUser == null) {
            showAlert("Error", "User session not found.");
            return;
        }

        List<Subscription> subscriptions =
                subscriptionService.getSubscriptionsByUserId(
                        loggedInUser.getId());

        subscriptionTable.setItems(
                FXCollections.observableArrayList(subscriptions));
    }

    // ADD subscription
    @FXML
    private void handleAdd() {

        Subscription subscription = showSubscriptionDialog(null);

        if (subscription == null) {
            return;
        }

        subscription.setUserId(loggedInUser.getId());

        boolean success =
                subscriptionService.addSubscription(subscription);

        if (success) {
            loadSubscriptions();
            showAlert("Success", "Subscription added successfully!");
        } else {
            showAlert("Error", "Could not add subscription.");
        }
    }

    // EDIT selected subscription
    @FXML
    private void handleEdit() {

        Subscription selected =
                subscriptionTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Warning", "Please select a subscription to edit.");
            return;
        }

        Subscription updated =
                showSubscriptionDialog(selected);

        if (updated == null) {
            return;
        }

        updated.setId(selected.getId());
        updated.setUserId(loggedInUser.getId());

        boolean success =
                subscriptionService.updateSubscription(updated);

        if (success) {
            loadSubscriptions();
            showAlert("Success", "Subscription updated successfully!");
        } else {
            showAlert("Error", "Could not update subscription.");
        }
    }

    // DELETE selected subscription
    @FXML
    private void handleDelete() {

        Subscription selected =
                subscriptionTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Warning", "Please select a subscription to delete.");
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);

        confirmation.setTitle("Delete Subscription");
        confirmation.setHeaderText("Delete " + selected.getName() + "?");
        confirmation.setContentText(
                "Are you sure you want to delete this subscription?");

        confirmation.showAndWait().ifPresent(response -> {

            if (response == ButtonType.OK) {

                boolean success =
                        subscriptionService.deleteSubscription(
                                selected.getId(),
                                loggedInUser.getId());

                if (success) {
                    loadSubscriptions();
                    showAlert("Success",
                            "Subscription deleted successfully!");
                } else {
                    showAlert("Error",
                            "Could not delete subscription.");
                }
            }
        });
    }

    // Form used for both adding and editing
    private Subscription showSubscriptionDialog(
            Subscription existing) {

        Dialog<Subscription> dialog = new Dialog<>();

        dialog.setTitle(
                existing == null ? "Add Subscription" : "Edit Subscription");

        dialog.setHeaderText(
                existing == null
                        ? "Enter subscription details"
                        : "Update subscription details");

        ButtonType saveButton =
                new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);

        dialog.getDialogPane().getButtonTypes().addAll(
                saveButton, ButtonType.CANCEL);

        TextField nameField = new TextField();
        nameField.setPromptText("e.g. Netflix");

        TextField amountField = new TextField();
        amountField.setPromptText("e.g. 499");

        ComboBox<String> cycleField = new ComboBox<>(
                FXCollections.observableArrayList(
                        "Weekly", "Monthly", "Quarterly", "Yearly"));

        cycleField.setPromptText("Select billing cycle");

        DatePicker startDateField = new DatePicker();

        DatePicker dueDateField = new DatePicker();

        ComboBox<String> statusField = new ComboBox<>(
                FXCollections.observableArrayList(
                        "ACTIVE", "PAUSED", "CANCELLED"));

        statusField.setPromptText("Select status");

        // Fill existing values when editing
        if (existing != null) {

            nameField.setText(existing.getName());

            amountField.setText(
                    existing.getAmount().toPlainString());

            cycleField.setValue(existing.getBillingCycle());

            startDateField.setValue(existing.getStartDate());

            dueDateField.setValue(existing.getNextDueDate());

            statusField.setValue(existing.getStatus());

        } else {

            startDateField.setValue(LocalDate.now());

            dueDateField.setValue(LocalDate.now().plusMonths(1));

            statusField.setValue("ACTIVE");
        }

        GridPane grid = new GridPane();

        grid.setHgap(12);
        grid.setVgap(12);

        grid.add(new Label("Subscription Name:"), 0, 0);
        grid.add(nameField, 1, 0);

        grid.add(new Label("Amount (₹):"), 0, 1);
        grid.add(amountField, 1, 1);

        grid.add(new Label("Billing Cycle:"), 0, 2);
        grid.add(cycleField, 1, 2);

        grid.add(new Label("Start Date:"), 0, 3);
        grid.add(startDateField, 1, 3);

        grid.add(new Label("Next Due Date:"), 0, 4);
        grid.add(dueDateField, 1, 4);

        grid.add(new Label("Status:"), 0, 5);
        grid.add(statusField, 1, 5);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(button -> {

            if (button == saveButton) {

                try {

                    String name = nameField.getText().trim();

                    String amountText = amountField.getText().trim();

                    if (name.isEmpty()
                            || amountText.isEmpty()
                            || cycleField.getValue() == null
                            || startDateField.getValue() == null
                            || dueDateField.getValue() == null
                            || statusField.getValue() == null) {

                        showAlert("Validation Error",
                                "Please fill in all fields.");

                        return null;
                    }

                    BigDecimal amount =
                            new BigDecimal(amountText);

                    if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                        showAlert("Validation Error",
                                "Amount must be greater than zero.");
                        return null;
                    }

                    if (dueDateField.getValue().isBefore(
                            startDateField.getValue())) {

                        showAlert("Validation Error",
                                "Due date cannot be before start date.");

                        return null;
                    }

                    int id = existing == null ? 0 : existing.getId();

                    return new Subscription(
                            id,
                            loggedInUser.getId(),
                            name,
                            amount,
                            cycleField.getValue(),
                            startDateField.getValue(),
                            dueDateField.getValue(),
                            statusField.getValue()
                    );

                } catch (NumberFormatException e) {

                    showAlert("Validation Error",
                            "Please enter a valid amount.");

                    return null;
                }
            }

            return null;
        });

        return dialog.showAndWait().orElse(null);
    }

    // Back to dashboard
    @FXML
    private void handleBack() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/dashboard.fxml"));

            Parent root = loader.load();

            DashboardController controller = loader.getController();

            controller.setUser(loggedInUser);

            Stage stage = (Stage) subscriptionTable.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("SubTrack - Dashboard");

        } catch (Exception e) {

            e.printStackTrace();

            showAlert("Error", "Could not open dashboard.");
        }
    }

    private void showAlert(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}
