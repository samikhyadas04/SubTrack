
package com.subtrack;

import java.util.List;

import com.subtrack.model.Payment;
import com.subtrack.service.PaymentService;

public class TestPaymentService {

    public static void main(String[] args) {

        PaymentService service = new PaymentService();

        // READ: Fetch all payments for user ID 3
        List<Payment> payments = service.getPaymentsByUserId(3);

        System.out.println("========== PAYMENT HISTORY ==========");

        if (payments.isEmpty()) {
            System.out.println("No payments found.");
        } else {

            for (Payment p : payments) {

                System.out.println("Payment ID: " + p.getId());
                System.out.println("User ID: " + p.getUserId());
                System.out.println("Subscription ID: "
                        + p.getSubscriptionId());
                System.out.println("Bill ID: " + p.getBillId());
                System.out.println("Amount: Rs. " + p.getAmount());
                System.out.println("Payment Date: "
                        + p.getPaymentDate());
                System.out.println("Payment Method: "
                        + p.getPaymentMethod());
                System.out.println("Payment Status: "
                        + p.getPaymentStatus());

                System.out.println("------------------------------------");
            }
        }

        System.out.println("Total Payments: " + payments.size());
    }
}
