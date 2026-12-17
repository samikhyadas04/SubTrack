
package com.subtrack.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Bill {

    private int id;
    private int userId;
    private String billName;
    private String category;
    private BigDecimal amount;
    private String billingCycle;
    private LocalDate dueDate;
    private String status;

    // Constructor
    public Bill(int id, int userId, String billName,
                String category, BigDecimal amount,
                String billingCycle, LocalDate dueDate,
                String status) {

        this.id = id;
        this.userId = userId;
        this.billName = billName;
        this.category = category;
        this.amount = amount;
        this.billingCycle = billingCycle;
        this.dueDate = dueDate;
        this.status = status;
    }

    // Getters

    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public String getBillName() {
        return billName;
    }

    public String getCategory() {
        return category;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getBillingCycle() {
        return billingCycle;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public String getStatus() {
        return status;
    }

    // Setters

    public void setId(int id) {
        this.id = id;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setBillName(String billName) {
        this.billName = billName;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setBillingCycle(String billingCycle) {
        this.billingCycle = billingCycle;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
