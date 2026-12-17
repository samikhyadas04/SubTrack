
USE subtrack;

-- First, register a demo account through the SubTrack application.
-- Then use that account's email below.

SET @user_id = (
    SELECT id
    FROM users
    WHERE email = 'demo@example.com'
);

-- Stop if the demo account does not exist.
-- Replace demo@example.com with the registered demo account email.

-- Sample subscriptions
INSERT INTO subscriptions
(user_id, name, amount, billing_cycle, start_date, next_due_date, status)
VALUES
(@user_id, 'Netflix', 499.00, 'MONTHLY',
 CURDATE(), DATE_ADD(CURDATE(), INTERVAL 10 DAY), 'ACTIVE'),

(@user_id, 'Spotify', 119.00, 'MONTHLY',
 CURDATE(), DATE_ADD(CURDATE(), INTERVAL 15 DAY), 'ACTIVE'),

(@user_id, 'Amazon Prime', 1499.00, 'YEARLY',
 CURDATE(), DATE_ADD(CURDATE(), INTERVAL 30 DAY), 'ACTIVE');


-- Sample bills
INSERT INTO bills
(user_id, bill_name, category, amount, billing_cycle,
 billing_period_start, billing_period_end, due_date, status)
VALUES
(@user_id, 'Electricity', 'Utilities', 1200.00, 'MONTHLY',
 CURDATE(), DATE_ADD(CURDATE(), INTERVAL 30 DAY),
 DATE_ADD(CURDATE(), INTERVAL 7 DAY), 'PENDING'),

(@user_id, 'Internet', 'Utilities', 799.00, 'MONTHLY',
 CURDATE(), DATE_ADD(CURDATE(), INTERVAL 30 DAY),
 DATE_ADD(CURDATE(), INTERVAL 12 DAY), 'PENDING');


-- Sample payment
SET @subscription_id = (
    SELECT id FROM subscriptions
    WHERE user_id = @user_id AND name = 'Netflix'
    ORDER BY id DESC LIMIT 1
);

INSERT INTO payments
(user_id, subscription_id, bill_id, amount,
 payment_date, payment_method, payment_status)
VALUES
(@user_id, @subscription_id, NULL, 499.00,
 CURDATE(), 'UPI', 'SUCCESS');
