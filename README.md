# 💳 SubTrack

<p align="center">
  <img src="assets/subtrack-banner.png"
       width="100%"
       alt="SubTrack - Subscription and Bill Manager">
</p>
<p align="center">
  <b>Track subscriptions. Manage bills. Stay organized.</b>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-26-orange?style=for-the-badge&amp;logo=openjdk&amp;logoColor=white" />
  <img src="https://img.shields.io/badge/JavaFX-27-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/JDBC-Database-green?style=for-the-badge" />
  <img src="https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&amp;logo=mysql&amp;logoColor=white" />
  <img src="https://img.shields.io/badge/Maven-Build-orange?style=for-the-badge&amp;logo=apachemaven&amp;logoColor=white" />
</p>

<p align="center">
  A Java desktop application to manage subscriptions, recurring bills, upcoming payments and payment history in one place.
</p>

<p align="center">
  <a href="#features">Features</a> ·
  <a href="#tech-stack">Tech Stack</a> ·
  <a href="#project-structure">Project Structure</a> ·
  <a href="#getting-started">Getting Started</a>
</p>

---

## ✨ Why SubTrack?

Managing multiple subscriptions and recurring bills can be difficult. SubTrack provides a centralized platform to track expenses, monitor due dates and maintain payment records.
## 🚀 Features

<table>
  <tr>
    <td>🔐 <b>Authentication</b><br>User registration and login</td>
    <td>📺 <b>Subscriptions</b><br>Add, edit and delete subscriptions</td>
  </tr>
  <tr>
    <td>🧾 <b>Bill Management</b><br>Manage recurring bills</td>
    <td>💳 <b>Payment History</b><br>Track previous payments</td>
  </tr>
  <tr>
    <td>⏰ <b>Due-Date Tracking</b><br>Monitor upcoming and overdue payments</td>
    <td>📊 <b>Dashboard</b><br>View an overview of your finances</td>
  </tr>
</table>

## 🛠️ Tech Stack
<p>
  <img src="https://img.shields.io/badge/Java-26-orange?style=flat-square&amp;logo=openjdk" />
  <img src="https://img.shields.io/badge/JavaFX-27-blue?style=flat-square" />
  <img src="https://img.shields.io/badge/JDBC-Connectivity-green?style=flat-square" />
  <img src="https://img.shields.io/badge/MySQL-8.0-4479A1?style=flat-square&amp;logo=mysql" />
  <img src="https://img.shields.io/badge/Maven-Build-orange?style=flat-square&amp;logo=apachemaven" />
</p>

- **Java 26** – Application logic
- **JavaFX 27** – Desktop user interface
- **JDBC** – Database connectivity
- **MySQL 8** – Data storage
- **Maven** – Dependency management

## 📸 Screenshots

<p align="center">
  <i>Application screenshots coming soon.</i>
</p>

## 📁 Project Structure

```text
src/
└── main/
    ├── java/
    │   └── com/
    │       └── subtrack/
    │           ├── App.java
    │           ├── config/
    │           ├── model/
    │           ├── dao/
    │           ├── service/
    │           ├── controller/
    │           └── util/
    └── resources/
        └── fxml/
```

## ⚙️ Getting Started

**1. Clone the repository**

```bash
git clone https://github.com/samikhyadas04/SubTrack.git
cd SubTrack
```

**2. Create the database**

```sql
mvn clean javafx:run
```

**3. Configure database credentials**

Update your MySQL username and password in `DBConnection.java`.

**4. Run the application**

Open the project in VS Code and run the main JavaFX application class with the required dependencies configured.

## 🔮 Future Enhancements

- Automated payment reminders
- Monthly expense analytics
- Email notifications
- Expense visualization

---

## 👩‍💻 Author

**Samikhya Das**

[![GitHub](https://img.shields.io/badge/GitHub-samikhyadas04-black?style=for-the-badge&amp;logo=github)](https://github.com/samikhyadas04)


