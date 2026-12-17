
package com.subtrack.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.ArrayList;

import com.subtrack.dao.SubscriptionDAO;
import com.subtrack.model.Subscription;

public class SubscriptionService {

    private SubscriptionDAO subscriptionDAO;

    public SubscriptionService() {
        this.subscriptionDAO = new SubscriptionDAO();
    }

    // CREATE: Add subscription
    public boolean addSubscription(Subscription subscription) {

        if (subscription == null) {
            return false;
        }

        if (subscription.getName() == null ||
            subscription.getName().trim().isEmpty()) {
            return false;
        }

        if (subscription.getAmount() == null ||
            subscription.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        if (subscription.getUserId() <= 0) {
            return false;
        }

        return subscriptionDAO.addSubscription(subscription);
    }

    // READ: Get subscriptions by user ID
    public List<Subscription> getSubscriptionsByUserId(int userId) {

        if (userId <= 0) {
            return new ArrayList<>();
        }

        return subscriptionDAO.getSubscriptionsByUserId(userId);
    }

    // UPDATE: Update subscription
    public boolean updateSubscription(Subscription subscription) {

        if (subscription == null) {
            return false;
        }

        if (subscription.getId() <= 0 ||
            subscription.getUserId() <= 0) {
            return false;
        }

        if (subscription.getName() == null ||
            subscription.getName().trim().isEmpty()) {
            return false;
        }

        if (subscription.getAmount() == null ||
            subscription.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        return subscriptionDAO.updateSubscription(subscription);
    }

    // DELETE: Delete subscription
    public boolean deleteSubscription(int subscriptionId, int userId) {

        if (subscriptionId <= 0 || userId <= 0) {
            return false;
        }

        return subscriptionDAO.deleteSubscription(subscriptionId, userId);
    }
}
