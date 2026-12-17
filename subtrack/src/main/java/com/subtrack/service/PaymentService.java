
package com.subtrack.service;

import java.math.BigDecimal;
import java.util.List;

import com.subtrack.dao.PaymentDAO;
import com.subtrack.model.Payment;
import com.subtrack.model.Subscription;
import com.subtrack.model.Bill;

public class PaymentService {

    private PaymentDAO paymentDAO;
    private SubscriptionService subscriptionService;
    private BillService billService;

    public PaymentService() {
        this.paymentDAO = new PaymentDAO();
        this.subscriptionService = new SubscriptionService();
        this.billService = new BillService();
    }

    // Validate common payment details
    private boolean isPaymentValid(Payment payment) {

        if (payment == null) {
            return false;
        }

        if (payment.getUserId() <= 0) {
            return false;
        }

        if (payment.getAmount() == null ||
            payment.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        if (payment.getPaymentDate() == null) {
            return false;
        }

        if (payment.getPaymentMethod() == null ||
            payment.getPaymentMethod().isBlank()) {
            return false;
        }

        if (payment.getPaymentStatus() == null ||
            payment.getPaymentStatus().isBlank()) {
            return false;
        }

        // Exactly one reference must be provided
        boolean hasSubscription =
                payment.getSubscriptionId() != null;

        boolean hasBill =
                payment.getBillId() != null;

        if (hasSubscription == hasBill) {
            return false;
        }

        if (hasSubscription && payment.getSubscriptionId() <= 0) {
            return false;
        }

        if (hasBill && payment.getBillId() <= 0) {
            return false;
        }

        return true;
    }

    // Verify that the subscription or bill belongs to the user
    private boolean isReferenceValid(Payment payment) {

        if (payment.getSubscriptionId() != null) {

            List<Subscription> subscriptions =
                    subscriptionService.getSubscriptionsByUserId(
                            payment.getUserId());

            return subscriptions.stream().anyMatch(
                    s -> s.getId() == payment.getSubscriptionId());
        }

        if (payment.getBillId() != null) {

            List<Bill> bills =
                    billService.getBillsByUserId(
                            payment.getUserId());

            return bills.stream().anyMatch(
                    b -> b.getId() == payment.getBillId());
        }

        return false;
    }

    // 1. ADD PAYMENT
    public boolean addPayment(Payment payment) {

        if (!isPaymentValid(payment)) {
            return false;
        }

        if (!isReferenceValid(payment)) {
            return false;
        }

        return paymentDAO.addPayment(payment);
    }

    // 2. GET PAYMENTS BY USER ID
    public List<Payment> getPaymentsByUserId(int userId) {

        if (userId <= 0) {
            return List.of();
        }

        return paymentDAO.getPaymentsByUserId(userId);
    }

    // 3. UPDATE PAYMENT
    public boolean updatePayment(Payment payment) {

        if (!isPaymentValid(payment)) {
            return false;
        }

        if (payment.getId() <= 0) {
            return false;
        }

        if (!isReferenceValid(payment)) {
            return false;
        }

        return paymentDAO.updatePayment(payment);
    }

    // 4. DELETE PAYMENT
    public boolean deletePayment(int paymentId, int userId) {

        if (paymentId <= 0 || userId <= 0) {
            return false;
        }

        return paymentDAO.deletePayment(paymentId, userId);
    }
}
