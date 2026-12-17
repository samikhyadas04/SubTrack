
package com.subtrack.controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import com.subtrack.model.User;
import com.subtrack.model.Subscription;
import com.subtrack.model.Bill;

import com.subtrack.service.SubscriptionService;
import com.subtrack.service.BillService;

public class DashboardController {

    @FXML
    private Label welcomeLabel;

    @FXML
    private Label subscriptionTotalLabel;

    @FXML
    private Label billTotalLabel;

    @FXML
    private TableView<PaymentRow> upcomingPaymentsTable;

    @FXML
    private TableColumn<PaymentRow, String> paymentNameColumn;

    @FXML
    private TableColumn<PaymentRow, String> paymentTypeColumn;

    @FXML
    private TableColumn<PaymentRow, String> paymentAmountColumn;

    @FXML
    private TableColumn<PaymentRow, String> paymentDueDateColumn;

    @FXML
    private TableColumn<PaymentRow, String> paymentStatusColumn;

    private final SubscriptionService subscriptionService =
            new SubscriptionService();

    private final BillService billService =
            new BillService();

    private User loggedInUser;

    @FXML
    public void initialize() {

        paymentNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("name"));

        paymentTypeColumn.setCellValueFactory(
                new PropertyValueFactory<>("type"));

        paymentAmountColumn.setCellValueFactory(
                new PropertyValueFactory<>("amount"));

        paymentDueDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("dueDate"));

        paymentStatusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status"));
    }

    // Navigate to Subscriptions
    @FXML
    private void handleSubscriptions() {

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/subscriptions.fxml"));

            Parent root = loader.load();

            SubscriptionController controller = loader.getController();
            controller.setUser(loggedInUser);

            Stage stage = (Stage) welcomeLabel.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("SubTrack - Subscriptions");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Navigate to Bills
    @FXML
    private void handleBills() {

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/bills.fxml"));

            Parent root = loader.load();

            BillController controller = loader.getController();
            controller.setUser(loggedInUser);

            Stage stage = (Stage) welcomeLabel.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("SubTrack - Bills");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Navigate to Payment History
    @FXML
    private void handlePaymentHistory() {

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/payment-history.fxml"));

            Parent root = loader.load();

            PaymentController controller = loader.getController();
            controller.setUser(loggedInUser);

            Stage stage = (Stage) welcomeLabel.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("SubTrack - Payment History");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Receive logged-in user
    public void setUser(User user) {

        this.loggedInUser = user;

        welcomeLabel.setText(
                "Welcome, " + user.getName() + "!");

        loadDashboardData(user.getId());
    }

    // Load dashboard data and track due dates
    private void loadDashboardData(int userId) {

        List<Subscription> subscriptions =
                subscriptionService.getSubscriptionsByUserId(userId);

        List<Bill> bills =
                billService.getBillsByUserId(userId);

        BigDecimal subscriptionTotal = BigDecimal.ZERO;
        BigDecimal billTotal = BigDecimal.ZERO;

        List<PaymentRow> paymentRows = new ArrayList<>();

        LocalDate today = LocalDate.now();
        LocalDate next7Days = today.plusDays(7);

        // Process subscriptions
        for (Subscription subscription : subscriptions) {

            subscriptionTotal = subscriptionTotal.add(
                    subscription.getAmount());

            LocalDate dueDate = subscription.getNextDueDate();

            if (dueDate == null ||
                    !"ACTIVE".equalsIgnoreCase(subscription.getStatus())) {
                continue;
            }

            String status;

            if (dueDate.isBefore(today)) {
                status = "OVERDUE";
            } else if (dueDate.isEqual(today)) {
                status = "DUE TODAY";
            } else if (!dueDate.isAfter(next7Days)) {
                status = "UPCOMING";
            } else {
                continue;
            }

            paymentRows.add(new PaymentRow(
                    subscription.getName(),
                    "Subscription",
                    "₹" + subscription.getAmount().toPlainString(),
                    dueDate.toString(),
                    status
            ));
        }

        // Process bills
        for (Bill bill : bills) {

            billTotal = billTotal.add(bill.getAmount());

            LocalDate dueDate = bill.getDueDate();

            if (dueDate == null ||
                    !"PENDING".equalsIgnoreCase(bill.getStatus())) {
                continue;
            }

            String status;

            if (dueDate.isBefore(today)) {
                status = "OVERDUE";
            } else if (dueDate.isEqual(today)) {
                status = "DUE TODAY";
            } else if (!dueDate.isAfter(next7Days)) {
                status = "UPCOMING";
            } else {
                continue;
            }

            paymentRows.add(new PaymentRow(
                    bill.getBillName(),
                    "Bill",
                    "₹" + bill.getAmount().toPlainString(),
                    dueDate.toString(),
                    status
            ));
        }

        // Update subscription total
        subscriptionTotalLabel.setText(
                "₹" + subscriptionTotal.toPlainString());

        // Update bill total
        billTotalLabel.setText(
                "₹" + billTotal.toPlainString());

        // Sort by nearest due date
        paymentRows.sort(
                Comparator.comparing(
                        row -> LocalDate.parse(row.getDueDate())
                )
        );

        // Display upcoming and overdue payments
        upcomingPaymentsTable.setItems(
                FXCollections.observableArrayList(paymentRows)
        );
    }

    // Getter for logged-in user
    public User getLoggedInUser() {
        return loggedInUser;
    }

    // Table row model
    public static class PaymentRow {

        private final String name;
        private final String type;
        private final String amount;
        private final String dueDate;
        private final String status;

        public PaymentRow(
                String name,
                String type,
                String amount,
                String dueDate,
                String status) {

            this.name = name;
            this.type = type;
            this.amount = amount;
            this.dueDate = dueDate;
            this.status = status;
        }

        public String getName() {
            return name;
        }

        public String getType() {
            return type;
        }

        public String getAmount() {
            return amount;
        }

        public String getDueDate() {
            return dueDate;
        }

        public String getStatus() {
            return status;
        }
    }
}
