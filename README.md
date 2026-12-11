# SubTrack
# SubTrack 💳

A Java-based desktop application to manage subscriptions and recurring bills in one place.

## About

SubTrack helps users keep track of their subscriptions, recurring expenses, upcoming payments and payment history through a simple dashboard.

## Features

- User Registration & Login
- Subscription Management (Add, Update, Delete)
- Recurring Bill Management
- Payment History Tracking
- Upcoming & Overdue Payment Tracking
- Dashboard Overview

## Tech Stack

- **Java 21** – Core application logic
- **JavaFX** – Desktop UI
- **JDBC** – Database connectivity
- **MySQL 8** – Database
- **Maven** – Dependency management

## Project Structure

```text
SubTrack/
├── src/main/java/
│   ├── config/
│   ├── model/
│   ├── dao/
│   ├── service/
│   ├── controller/
│   └── util/
├── src/main/resources/
├── database/
├── pom.xml
└── README.md
```

## Setup

1. Clone the repository:
   ```bash
   git clone https://github.com/samikhyadas04/SubTrack.git
   ```

2. Create a MySQL database:
   ```sql
   CREATE DATABASE subtrack;
   ```

3. Configure your database credentials.

4. Run the JavaFX application from your IDE.

## Future Enhancements

- Automated payment reminders
- Monthly expense analytics
- Email notifications
- Expense visualization

## Author

**Samikhya Das**


---

*SubTrack – Track subscriptions. Manage bills. Stay organized.*
