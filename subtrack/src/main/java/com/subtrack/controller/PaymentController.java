
package com.subtrack.controller;

import com.subtrack.model.*;
import com.subtrack.service.*;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class PaymentController {

    @FXML private TableView<PaymentRow> paymentTable;
    @FXML private TableColumn<PaymentRow, String> nameColumn;
    @FXML private TableColumn<PaymentRow, String> typeColumn;
    @FXML private TableColumn<PaymentRow, BigDecimal> amountColumn;
    @FXML private TableColumn<PaymentRow, LocalDate> dateColumn;
    @FXML private TableColumn<PaymentRow, String> methodColumn;
    @FXML private TableColumn<PaymentRow, String> statusColumn;

    private final PaymentService paymentService = new PaymentService();
    private final SubscriptionService subscriptionService =
            new SubscriptionService();
    private final BillService billService = new BillService();

    private final ObservableList<PaymentRow> paymentList =
            FXCollections.observableArrayList();

    private User loggedInUser;
    private List<Subscription> subscriptions;
    private List<Bill> bills;

    @FXML
    public void initialize() {

        nameColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getName()));

        typeColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getType()));

        amountColumn.setCellValueFactory(data ->
                new SimpleObjectProperty<>(data.getValue().getPayment().getAmount()));

        dateColumn.setCellValueFactory(data ->
                new SimpleObjectProperty<>(data.getValue().getPayment().getPaymentDate()));

        methodColumn.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getPayment().getPaymentMethod()));

        statusColumn.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getPayment().getPaymentStatus()));

        paymentTable.setItems(paymentList);
    }

    public void setUser(User user) {
        this.loggedInUser = user;
        loadPayments();
    }

    private void loadPayments() {

        if (loggedInUser == null) return;

        subscriptions = subscriptionService.getSubscriptionsByUserId(
                loggedInUser.getId());

        bills = billService.getBillsByUserId(
                loggedInUser.getId());

        paymentList.clear();

        List<Payment> payments =
                paymentService.getPaymentsByUserId(loggedInUser.getId());

        for (Payment payment : payments) {

            String name = "Unknown";
            String type = "Unknown";

            if (payment.getSubscriptionId() != null) {
                type = "Subscription";

                for (Subscription s : subscriptions) {
                    if (s.getId() == payment.getSubscriptionId()) {
                        name = s.getName();
                        break;
                    }
                }

            } else if (payment.getBillId() != null) {
                type = "Bill";

                for (Bill b : bills) {
                    if (b.getId() == payment.getBillId()) {
                        name = b.getBillName();
                        break;
                    }
                }
            }

            paymentList.add(new PaymentRow(payment, name, type));
        }
    }

    @FXML
    private void handleAdd() {
        showPaymentDialog(null);
    }

    @FXML
    private void handleEdit() {

        PaymentRow selected =
                paymentTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Please select a payment to edit.");
            return;
        }

        showPaymentDialog(selected.getPayment());
    }

    @FXML
    private void handleDelete() {

        PaymentRow selected =
                paymentTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Please select a payment to delete.");
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Delete Payment");
        confirmation.setHeaderText("Delete this payment?");
        confirmation.setContentText("This action cannot be undone.");

        confirmation.showAndWait().ifPresent(response -> {

            if (response == ButtonType.OK) {

                boolean deleted = paymentService.deletePayment(
                        selected.getPayment().getId(),
                        loggedInUser.getId());

                if (deleted) {
                    loadPayments();
                    showAlert("Payment deleted successfully.");
                } else {
                    showAlert("Could not delete payment.");
                }
            }
        });
    }

    private void showPaymentDialog(Payment existingPayment) {

        Dialog<Payment> dialog = new Dialog<>();

        dialog.setTitle(existingPayment == null
                ? "Add Payment" : "Edit Payment");

        dialog.setHeaderText("Enter payment details");

        ButtonType saveButton =
                new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);

        dialog.getDialogPane().getButtonTypes().addAll(
                saveButton, ButtonType.CANCEL);

        ComboBox<String> typeBox = new ComboBox<>();
        typeBox.getItems().addAll("Subscription", "Bill");

        ComboBox<ReferenceOption> referenceBox = new ComboBox<>();

        TextField amountField = new TextField();
        DatePicker datePicker = new DatePicker(LocalDate.now());

        ComboBox<String> methodBox = new ComboBox<>();
        methodBox.getItems().addAll(
                "UPI", "Credit Card", "Debit Card", "Net Banking", "Cash");

        ComboBox<String> statusBox = new ComboBox<>();
        statusBox.getItems().addAll("PAID", "PENDING", "FAILED");

        typeBox.valueProperty().addListener((obs, oldValue, newValue) -> {

            referenceBox.getItems().clear();

            if ("Subscription".equals(newValue)) {
                for (Subscription s : subscriptions) {
                    referenceBox.getItems().add(
                            new ReferenceOption(s.getId(), s.getName()));
                }
            } else if ("Bill".equals(newValue)) {
                for (Bill b : bills) {
                    referenceBox.getItems().add(
                            new ReferenceOption(b.getId(), b.getBillName()));
                }
            }
        });

        if (existingPayment != null) {

            if (existingPayment.getSubscriptionId() != null) {
                typeBox.setValue("Subscription");
            } else {
                typeBox.setValue("Bill");
            }

            int referenceId = existingPayment.getSubscriptionId() != null
                    ? existingPayment.getSubscriptionId()
                    : existingPayment.getBillId();

            for (ReferenceOption option : referenceBox.getItems()) {
                if (option.getId() == referenceId) {
                    referenceBox.setValue(option);
                    break;
                }
            }

            amountField.setText(existingPayment.getAmount().toString());
            datePicker.setValue(existingPayment.getPaymentDate());
            methodBox.setValue(existingPayment.getPaymentMethod());
            statusBox.setValue(existingPayment.getPaymentStatus());

        } else {
            typeBox.setValue("Subscription");
            statusBox.setValue("PAID");
        }

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);

        grid.addRow(0, new Label("Payment Type:"), typeBox);
        grid.addRow(1, new Label("Subscription / Bill:"), referenceBox);
        grid.addRow(2, new Label("Amount:"), amountField);
        grid.addRow(3, new Label("Payment Date:"), datePicker);
        grid.addRow(4, new Label("Payment Method:"), methodBox);
        grid.addRow(5, new Label("Payment Status:"), statusBox);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(button -> {

            if (button != saveButton) return null;

            try {

                if (typeBox.getValue() == null
                        || referenceBox.getValue() == null
                        || datePicker.getValue() == null
                        || methodBox.getValue() == null
                        || statusBox.getValue() == null
                        || amountField.getText().isBlank()) {

                    showAlert("Please fill in all fields.");
                    return null;
                }

                BigDecimal amount =
                        new BigDecimal(amountField.getText().trim());

                if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                    showAlert("Amount must be greater than zero.");
                    return null;
                }

                Integer subscriptionId = null;
                Integer billId = null;

                if ("Subscription".equals(typeBox.getValue())) {
                    subscriptionId = referenceBox.getValue().getId();
                } else {
                    billId = referenceBox.getValue().getId();
                }

                int paymentId = existingPayment == null
                        ? 0 : existingPayment.getId();

                return new Payment(
                        paymentId,
                        loggedInUser.getId(),
                        subscriptionId,
                        billId,
                        amount,
                        datePicker.getValue(),
                        methodBox.getValue(),
                        statusBox.getValue());

            } catch (NumberFormatException e) {
                showAlert("Enter a valid amount.");
                return null;
            }
        });

        dialog.showAndWait().ifPresent(payment -> {

            boolean success;

            if (existingPayment == null) {
                success = paymentService.addPayment(payment);
            } else {
                success = paymentService.updatePayment(payment);
            }

            if (success) {
                loadPayments();
                showAlert("Payment saved successfully.");
            } else {
                showAlert("Could not save payment. Check the details.");
            }
        });
    }

    @FXML
    private void handleBack() {

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/dashboard.fxml"));

            Parent root = loader.load();

            DashboardController controller = loader.getController();
            controller.setUser(loggedInUser);

            Stage stage = (Stage) paymentTable.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("SubTrack - Dashboard");

        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Could not open Dashboard.");
        }
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static class PaymentRow {

        private final Payment payment;
        private final String name;
        private final String type;

        public PaymentRow(Payment payment, String name, String type) {
            this.payment = payment;
            this.name = name;
            this.type = type;
        }

        public Payment getPayment() {
            return payment;
        }

        public String getName() {
            return name;
        }

        public String getType() {
            return type;
        }
    }

    private static class ReferenceOption {

        private final int id;
        private final String name;

        public ReferenceOption(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public int getId() {
            return id;
        }

        @Override
        public String toString() {
            return name;
        }
    }
}
