
CREATE DATABASE IF NOT EXISTS subtrack;

USE subtrack;

-- 1. Users table
CREATE TABLE users (
    id INT NOT NULL AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    created_at TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,

    PRIMARY KEY (id),
    UNIQUE KEY email (email)
) ENGINE=InnoDB;


-- 2. Subscriptions table
CREATE TABLE subscriptions (
    id INT NOT NULL AUTO_INCREMENT,
    user_id INT NOT NULL,
    name VARCHAR(100) NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    billing_cycle VARCHAR(20) NOT NULL,
    start_date DATE NOT NULL,
    next_due_date DATE NOT NULL,
    status VARCHAR(20) DEFAULT 'ACTIVE',
    created_at TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,

    PRIMARY KEY (id),
    KEY user_id (user_id),

    CONSTRAINT subscriptions_ibfk_1
        FOREIGN KEY (user_id) REFERENCES users(id),

    CONSTRAINT subscriptions_chk_1
        CHECK (amount > 0)
) ENGINE=InnoDB;


-- 3. Bills table
CREATE TABLE bills (
    id INT NOT NULL AUTO_INCREMENT,
    user_id INT NOT NULL,
    bill_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    billing_cycle VARCHAR(20) NOT NULL,
    billing_period_start DATE DEFAULT NULL,
    billing_period_end DATE DEFAULT NULL,
    due_date DATE NOT NULL,
    status VARCHAR(20) DEFAULT 'PENDING',
    created_at TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,

    PRIMARY KEY (id),
    KEY user_id (user_id),

    CONSTRAINT bills_ibfk_1
        FOREIGN KEY (user_id) REFERENCES users(id),

    CONSTRAINT bills_chk_1
        CHECK (amount > 0)
) ENGINE=InnoDB;


-- 4. Payments table
CREATE TABLE payments (
    id INT NOT NULL AUTO_INCREMENT,
    user_id INT NOT NULL,
    subscription_id INT DEFAULT NULL,
    bill_id INT DEFAULT NULL,
    amount DECIMAL(10,2) NOT NULL,
    payment_date DATE NOT NULL,
    payment_method VARCHAR(30) DEFAULT NULL,
    payment_status VARCHAR(20) NOT NULL,

    PRIMARY KEY (id),
    KEY user_id (user_id),
    KEY subscription_id (subscription_id),
    KEY bill_id (bill_id),

    CONSTRAINT payments_ibfk_1
        FOREIGN KEY (user_id) REFERENCES users(id),

    CONSTRAINT payments_ibfk_2
        FOREIGN KEY (subscription_id) REFERENCES subscriptions(id),

    CONSTRAINT payments_ibfk_3
        FOREIGN KEY (bill_id) REFERENCES bills(id),

    CONSTRAINT payments_chk_1
        CHECK (amount > 0),

    CONSTRAINT payments_chk_2
        CHECK (
            (subscription_id IS NOT NULL AND bill_id IS NULL)
            OR
            (subscription_id IS NULL AND bill_id IS NOT NULL)
        )
) ENGINE=InnoDB;
