# Anudip_Foundation_ITPR_Project
🏦 Java Console Project using JDBC and MySQL — A simple Bank Account Management System that allows users to create, view, update, and delete bank accounts directly from the command line.
# 🏦 Bank Account Management System (Java + MySQL + JDBC)

A simple **Java console-based project** that connects to a **MySQL database** using **JDBC (Java Database Connectivity)**.  
This project demonstrates CRUD (Create, Read, Update, Delete) operations in a real-world example — managing bank accounts.

---

## 📋 Project Overview

The **Bank Account Management System** allows users to manage customer bank accounts through the command line.  
It performs essential banking operations such as:

- 🟢 Creating a new bank account  
- 📋 Viewing all existing accounts  
- ✏️ Updating account balance  
- ❌ Deleting (closing) an account  

The project uses **Java JDBC** to connect to a **MySQL database**, making it a great learning project for beginners in database programming.

---

## ⚙️ Technologies Used

| Component | Description |
|------------|-------------|
| **Java** | Programming language used for logic and database connectivity |
| **JDBC (Java Database Connectivity)** | API used to connect Java application with MySQL database |
| **MySQL** | Database used to store account details |
| **VS Code / Command Prompt** | Environment used to write and run Java code |

---

## 🗄️ Database Setup (MySQL)

Run the following SQL commands in **MySQL Workbench** before running the program:

```sql
CREATE DATABASE bankdb;
USE bankdb;

CREATE TABLE account (
    acc_no INT PRIMARY KEY,
    name VARCHAR(50),
    balance DOUBLE
);
