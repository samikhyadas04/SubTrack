
package com.subtrack.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.ArrayList;

import com.subtrack.dao.BillDAO;
import com.subtrack.model.Bill;

public class BillService {

    private BillDAO billDAO;

    public BillService() {
        this.billDAO = new BillDAO();
    }

    // CREATE: Add bill
    public boolean addBill(Bill bill) {

        if (bill == null) {
            return false;
        }

        if (bill.getBillName() == null ||
            bill.getBillName().trim().isEmpty()) {
            return false;
        }

        if (bill.getAmount() == null ||
            bill.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        if (bill.getUserId() <= 0) {
            return false;
        }

        if (bill.getCategory() == null ||
            bill.getCategory().trim().isEmpty()) {
            return false;
        }

        if (bill.getDueDate() == null) {
            return false;
        }

        if (bill.getBillingCycle() == null ||
            bill.getBillingCycle().trim().isEmpty()) {
            return false;
        }

        return billDAO.addBill(bill);
    }

    // READ: Get bills by user ID
    public List<Bill> getBillsByUserId(int userId) {

        if (userId <= 0) {
            return new ArrayList<>();
        }

        return billDAO.getBillsByUserId(userId);
    }

    // UPDATE: Update bill
    public boolean updateBill(Bill bill) {

        if (bill == null) {
            return false;
        }

        if (bill.getId() <= 0 ||
            bill.getUserId() <= 0) {
            return false;
        }

        if (bill.getBillName() == null ||
            bill.getBillName().trim().isEmpty()) {
            return false;
        }

        if (bill.getAmount() == null ||
            bill.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        if (bill.getCategory() == null ||
            bill.getCategory().trim().isEmpty()) {
            return false;
        }

        if (bill.getDueDate() == null) {
            return false;
        }

        if (bill.getBillingCycle() == null ||
            bill.getBillingCycle().trim().isEmpty()) {
            return false;
        }

        return billDAO.updateBill(bill);
    }

    // DELETE: Delete bill
    public boolean deleteBill(int billId, int userId) {

        if (billId <= 0 || userId <= 0) {
            return false;
        }

        return billDAO.deleteBill(billId, userId);
    }
}
