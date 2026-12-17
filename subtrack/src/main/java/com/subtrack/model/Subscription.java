package com.subtrack.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Subscription {

    private int id;
    private int userId;
    private String name;
    private BigDecimal amount;
    private String billingCycle;
    private LocalDate startDate;
    private LocalDate nextDueDate;
    private String status;

    // Constructor
    public Subscription(int id, int userId, String name,
            BigDecimal amount, String billingCycle,
            LocalDate startDate, LocalDate nextDueDate,
            String status) {

        this.id = id;
        this.userId = userId;
        this.name = name;
        this.amount = amount;
        this.billingCycle = billingCycle;
        this.startDate = startDate;
        this.nextDueDate = nextDueDate;
        this.status = status;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getBillingCycle() { return billingCycle; }
    public void setBillingCycle(String billingCycle) {
        this.billingCycle = billingCycle;
    }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getNextDueDate() { return nextDueDate; }
    public void setNextDueDate(LocalDate nextDueDate) {
        this.nextDueDate = nextDueDate;
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}