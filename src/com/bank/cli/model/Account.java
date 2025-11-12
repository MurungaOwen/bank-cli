package com.bank.cli.model;

import java.io.Serializable;

public class Account implements Serializable {
    private static final long serialVersionUID = 1L;

    private String accountNumber;
    private String userId;  // links account to User
    private double balance;

    public Account(String accountNumber, String userId) {
        this.accountNumber = accountNumber;
        this.userId = userId;
        this.balance = 0.0;
    }

    // Getters
    public String getAccountNumber() { return accountNumber; }
    public String getUserId() { return userId; }
    public double getBalance() { return balance; }

    // Actions
    public void deposit(double amount) { if(amount > 0) balance += amount; }

    public boolean withdraw(double amount) {
        if(amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
}
