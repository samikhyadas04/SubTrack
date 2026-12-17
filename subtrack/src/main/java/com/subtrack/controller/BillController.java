
package com.subtrack.controller;

import com.subtrack.model.Bill;
import com.subtrack.model.User;
import com.subtrack.service.BillService;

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

public class BillController {

    @FXML private TableView<Bill> billTable;
    @FXML private TableColumn<Bill, String> nameColumn;
    @FXML private TableColumn<Bill, String> categoryColumn;
    @FXML private TableColumn<Bill, BigDecimal> amountColumn;
    @FXML private TableColumn<Bill, String> cycleColumn;
    @FXML private TableColumn<Bill, LocalDate> dueDateColumn;
    @FXML private TableColumn<Bill, String> statusColumn;

    private final BillService billService = new BillService();
    private final ObservableList<Bill> billList =
            FXCollections.observableArrayList();

    private User loggedInUser;

    @FXML
    public void initialize() {
        nameColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getBillName()));

        categoryColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getCategory()));

        amountColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleObjectProperty<>(
                        data.getValue().getAmount()));

        cycleColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getBillingCycle()));

        dueDateColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleObjectProperty<>(
                        data.getValue().getDueDate()));

        statusColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getStatus()));

        billTable.setItems(billList);
    }

    public void setUser(User user) {
        this.loggedInUser = user;
        loadBills();
    }

    private void loadBills() {
        if (loggedInUser == null) return;

        billList.setAll(
                billService.getBillsByUserId(loggedInUser.getId())
        );
    }

    @FXML
    private void handleAdd() {
        showBillDialog(null);
    }

    @FXML
    private void handleEdit() {
        Bill selected = billTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Please select a bill to edit.");
            return;
        }

        showBillDialog(selected);
    }

    @FXML
    private void handleDelete() {
        Bill selected = billTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Please select a bill to delete.");
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Delete Bill");
        confirmation.setHeaderText("Delete " + selected.getBillName() + "?");
        confirmation.setContentText("This action cannot be undone.");

        confirmation.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                boolean deleted = billService.deleteBill(
                        selected.getId(),
                        loggedInUser.getId()
                );

                if (deleted) {
                    loadBills();
                    showAlert("Bill deleted successfully.");
                } else {
                    showAlert("Could not delete bill.");
                }
            }
        });
    }

    private void showBillDialog(Bill existingBill) {

        Dialog<Bill> dialog = new Dialog<>();
        dialog.setTitle(existingBill == null ? "Add Bill" : "Edit Bill");
        dialog.setHeaderText("Enter bill details");

        ButtonType saveButton =
                new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);

        dialog.getDialogPane().getButtonTypes().addAll(
                saveButton, ButtonType.CANCEL
        );

        TextField nameField = new TextField();
        TextField categoryField = new TextField();
        TextField amountField = new TextField();

        ComboBox<String> cycleBox = new ComboBox<>();
        cycleBox.getItems().addAll(
                "Monthly", "Quarterly", "Yearly"
        );

        DatePicker dueDatePicker = new DatePicker();

        ComboBox<String> statusBox = new ComboBox<>();
        statusBox.getItems().addAll("PENDING", "PAID");
        statusBox.setValue("PENDING");

        if (existingBill != null) {
            nameField.setText(existingBill.getBillName());
            categoryField.setText(existingBill.getCategory());
            amountField.setText(existingBill.getAmount().toString());
            cycleBox.setValue(existingBill.getBillingCycle());
            dueDatePicker.setValue(existingBill.getDueDate());
            statusBox.setValue(existingBill.getStatus());
        }

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);

        grid.addRow(0, new Label("Bill Name:"), nameField);
        grid.addRow(1, new Label("Category:"), categoryField);
        grid.addRow(2, new Label("Amount:"), amountField);
        grid.addRow(3, new Label("Billing Cycle:"), cycleBox);
        grid.addRow(4, new Label("Due Date:"), dueDatePicker);
        grid.addRow(5, new Label("Status:"), statusBox);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(button -> {
            if (button != saveButton) return null;

            try {
                String name = nameField.getText().trim();
                String category = categoryField.getText().trim();
                BigDecimal amount =
                        new BigDecimal(amountField.getText().trim());

                String cycle = cycleBox.getValue();
                LocalDate dueDate = dueDatePicker.getValue();
                String status = statusBox.getValue();

                if (name.isEmpty() || category.isEmpty()
                        || cycle == null || dueDate == null
                        || status == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                    showAlert("Please enter valid details in all fields.");
                    return null;
                }

                int id = existingBill == null ? 0 : existingBill.getId();

                return new Bill(
                        id,
                        loggedInUser.getId(),
                        name,
                        category,
                        amount,
                        cycle,
                        dueDate,
                        status
                );

            } catch (NumberFormatException e) {
                showAlert("Please enter a valid amount.");
                return null;
            }
        });

        dialog.showAndWait().ifPresent(bill -> {
            boolean success;

            if (existingBill == null) {
                success = billService.addBill(bill);
            } else {
                success = billService.updateBill(bill);
            }

            if (success) {
                loadBills();
                showAlert("Bill saved successfully.");
            } else {
                showAlert("Could not save bill.");
            }
        });
    }

    @FXML
    private void handleBack() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/dashboard.fxml")
            );

            Parent root = loader.load();

            DashboardController controller = loader.getController();
            controller.setUser(loggedInUser);

            Stage stage = (Stage) billTable.getScene().getWindow();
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
}
