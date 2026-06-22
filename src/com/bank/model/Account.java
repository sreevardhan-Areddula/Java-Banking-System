package com.bank.model;

import java.sql.Timestamp;

public class Account {

    private int accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;
    private String pin;
    private Timestamp createdAt;

    // Default Constructor
    public Account() {
        this.accountNumber = 0;
        this.accountHolder = null;
        this.accountType = null;
        this.balance = 0.0;
        this.pin = null;
        this.createdAt = null;
    }

    // Parameterized Constructor
    public Account(int accountNumber, String accountHolder, String accountType,
                   double balance, String pin, Timestamp createdAt) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.accountType = accountType;
        this.balance = balance;
        this.pin = pin;
        this.createdAt = createdAt;
    }

    // Getters and Setters

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    // toString Method

    @Override
    public String toString() {
        return "Account{" +
                "accountNumber=" + accountNumber +
                ", accountHolder='" + accountHolder + '\'' +
                ", accountType='" + accountType + '\'' +
                ", balance=" + balance +
                ", createdAt=" + createdAt +
                '}';
    }
}