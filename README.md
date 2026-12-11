# 💳 SubTrack

<p align="center">
  <img src="https://capsule-render.vercel.app/api?type=rect&amp;color=0:0f172a,50:164e63,100:312e81&amp;height=190&amp;section=header&amp;text=SubTrack&amp;fontSize=65&amp;fontColor=67e8f9&amp;fontAlignY=40&amp;desc=Subscription%20%26%20Recurring%20Bill%20Manager&amp;descSize=17&amp;descColor=cbd5e1&amp;descAlignY=70" width="100%" />
</p>

<p align="center">
  <b>Track subscriptions. Manage bills. Stay organized.</b>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge&amp;logo=openjdk&amp;logoColor=white" />
  <img src="https://img.shields.io/badge/JavaFX-Desktop-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/JDBC-Database-green?style=for-the-badge" />
  <img src="https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&amp;logo=mysql&amp;logoColor=white" />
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

| Feature | Description |
|:---|:---|
| 🔐 Authentication | User registration and login |
| 📺 Subscriptions | Add, update and delete subscriptions |
| 🧾 Bill Management | Manage recurring monthly bills |
| 💳 Payment History | Track previous payments |
| ⏰ Due-Date Tracking | Monitor upcoming and overdue payments |
| 📊 Dashboard | Overview of subscriptions, bills and payments |

## 🛠️ Tech Stack

<p>
  <img src="https://img.shields.io/badge/Java-21-orange?style=flat-square&amp;logo=openjdk" />
  <img src="https://img.shields.io/badge/JavaFX-UI-blue?style=flat-square" />
  <img src="https://img.shields.io/badge/JDBC-Connectivity-green?style=flat-square" />
  <img src="https://img.shields.io/badge/MySQL-Database-4479A1?style=flat-square&amp;logo=mysql" />
</p>

- **Java 21** – Application logic
- **JavaFX** – Desktop user interface
- **JDBC** – Database connectivity
- **MySQL 8** – Data storage
- **Maven** – Dependency management

## 📸 Screenshots

<p align="center">
  <i>Application screenshots coming soon.</i>
</p>

## 📁 Project Structure

```text
SubTrack/
│
├── src/
│   └── main/
│       ├── java/
│       │   ├── config/
│       │   ├── model/
│       │   ├── dao/
│       │   ├── service/
│       │   ├── controller/
│       │   └── util/
│       └── resources/
│
├── database/
├── pom.xml
└── README.md
```

## ⚙️ Getting Started

**1. Clone the repository**

```bash
git clone https://github.com/samikhyadas04/SubTrack.git
cd SubTrack
```

**2. Create the database**

```sql
CREATE DATABASE subtrack;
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

<p align="center">
  Made with ❤️ using Java, JDBC &amp; MySQL
</p>
