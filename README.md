# TRUTH Bank Management System

## 📌 Project Description

**TRUTH Bank Management System** is a Java-based desktop banking application developed using **Advanced Java concepts and Java Swing**. The system provides a simple and interactive interface for managing bank accounts and performing essential banking operations.

The application supports **new account registration, secure login using Account ID and PIN, balance checking, deposits, withdrawals, and logout functionality**.

## 🚀 Key Features

* 🏦 Create a new bank account
* 🔐 Account ID and PIN-based login
* 💰 Check current account balance
* 💵 Deposit money
* 💸 Withdraw money
* ⚠️ Prevent withdrawals exceeding the available balance
* 💾 Automatically save account data
* 🔄 Load previously stored account data
* 🖥️ User-friendly Java Swing GUI
* 🚪 Logout functionality

The `Account` class manages the account ID, PIN, balance, deposit, and withdrawal operations.

## 🛠️ Technologies Used

* **Java**
* **Java Swing**
* **Java AWT**
* **Object-Oriented Programming (OOP)**
* **Serialization**
* **File Handling**
* **HashMap**
* **Exception Handling**
* **Event Handling**

## 💾 Data Storage

The project uses Java **Object Serialization** to store account information in `bank_data.ser`. The `BankController` maintains accounts using a `HashMap<String, Account>` and provides registration, login, save, and load functionality.

## 🎯 Objective

The main objective of this project is to demonstrate the practical implementation of **Advanced Java programming, GUI development, file handling, serialization, authentication, and object-oriented programming** by building a functional banking application.

## 📂 Main Components

* **`Account.java`** — Handles account details, PIN verification, balance, deposits, and withdrawals.
* **`BankController.java`** — Manages accounts, login, registration, and persistent data storage.
* **`TruthBankUI.java`** — Provides the graphical user interface for login, registration, dashboard, deposit, and withdrawal operations.

## ⭐ Project Highlight

**TRUTH Bank Management System** is a beginner-to-intermediate Java project that demonstrates how core banking operations can be implemented through a **GUI-based, object-oriented, file-persistent application**.
