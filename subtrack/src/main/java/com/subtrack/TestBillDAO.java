
package com.subtrack;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.subtrack.dao.BillDAO;
import com.subtrack.model.Bill;

public class TestBillDAO {

    public static void main(String[] args) {

        BillDAO dao = new BillDAO();

        // CREATE: Add a bill
        Bill bill = new Bill(
            0,
            3,
            "Electricity",
            "Utilities",
            new BigDecimal("1200.00"),
            "MONTHLY",
            LocalDate.now().plusDays(15),
            "PENDING"
        );

        boolean added = dao.addBill(bill);
        System.out.println("Bill added: " + added);

        // READ: Fetch bills
        List<Bill> bills = dao.getBillsByUserId(3);

        System.out.println("\nUser Bills:");

        for (Bill b : bills) {
            System.out.println("ID: " + b.getId());
            System.out.println("Name: " + b.getBillName());
            System.out.println("Category: " + b.getCategory());
            System.out.println("Amount: Rs. " + b.getAmount());
            System.out.println("Due Date: " + b.getDueDate());
            System.out.println("Status: " + b.getStatus());
            System.out.println("--------------------");
        }
        // UPDATE: Update electricity bill

Bill updatedBill = new Bill(
    4,
    3,
    "Electricity",
    "Utilities",
    new BigDecimal("1500.00"),
    "MONTHLY",
    LocalDate.now().plusDays(15),
    "PENDING"
);

boolean updated = dao.updateBill(updatedBill);

System.out.println("Bill updated: " + updated);
        
// DELETE: Delete electricity bill

boolean deleted = dao.deleteBill(4, 3);

System.out.println("Bill deleted: " + deleted);
    }
    
}
