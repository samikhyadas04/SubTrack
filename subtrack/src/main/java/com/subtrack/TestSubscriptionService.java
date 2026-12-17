
package com.subtrack;

import java.util.List;

import com.subtrack.model.Subscription;
import com.subtrack.service.SubscriptionService;

public class TestSubscriptionService {

    public static void main(String[] args) {

        SubscriptionService service = new SubscriptionService();

        // Fetch subscriptions for user ID 3
        List<Subscription> subscriptions =
                service.getSubscriptionsByUserId(3);

        System.out.println("User Subscriptions:");

        for (Subscription s : subscriptions) {

            System.out.println("ID: " + s.getId());
            System.out.println("Name: " + s.getName());
            System.out.println("Amount: Rs. " + s.getAmount());
            System.out.println("Billing Cycle: " + s.getBillingCycle());
            System.out.println("Status: " + s.getStatus());

            System.out.println("--------------------");
        }
    }
}
