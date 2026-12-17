
package com.subtrack;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.subtrack.model.Bill;
import com.subtrack.service.BillService;

public class TestBillService {

    public static void main(String[] args) {

        BillService service = new BillService();

        // Test 1: Fetch bills for user ID 3
        List<Bill> bills = service.getBillsByUserId(3);

        System.out.println("User Bills:");

        for (Bill b : bills) {
            System.out.println("ID: " + b.getId());
            System.out.println("Name: " + b.getBillName());
            System.out.println("Amount: Rs. " + b.getAmount());
            System.out.println("-------------------");
        }

        // Test 2: Check validation with an invalid amount
        Bill invalidBill = new Bill(
            0, 3, "Test Bill", "Utilities",
            new BigDecimal("-500"),
            "MONTHLY",
            LocalDate.now().plusDays(10),
            "PENDING"
        );

        boolean result = service.addBill(invalidBill);

        System.out.println("Invalid bill added: " + result);
    }
}
