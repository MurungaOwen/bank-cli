package com.bank.cli.service;

import com.bank.cli.dao.AccountDAO;
import com.bank.cli.model.Account;
import java.util.List;

public class AccountService {
    private final AccountDAO accountDAO = new AccountDAO();

    /** Create a new account for a user with optional initial deposit */
    public Account createAccount(String userId, String pin, double initialDeposit) {
        String accountNumber = "ACC" + System.currentTimeMillis(); // simple unique number
        Account account = new Account(accountNumber, userId, pin);
        account.deposit(initialDeposit);
        accountDAO.saveAccount(account);
        System.out.println("Account created: " + accountNumber + " | Balance: " + account.getBalance());
        return account;
    }
    /** View all accounts for a given user */
    public void viewAccounts(String userId) {
        List<Account> accounts = accountDAO.getAccountsByUserId(userId);
        if(accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        for(Account a : accounts) {
            System.out.println("Account: " + a.getAccountNumber() + " | Balance: " + a.getBalance());
        }
    }

    /** Deposit money into an account */
    public void deposit(String accountNumber, double amount) {
        Account account = accountDAO.getAccountByNumber(accountNumber);
        if(account != null) {
            account.deposit(amount);
            accountDAO.saveAccount(account); // update account persistence
            System.out.println("Deposited " + amount + ". New balance: " + account.getBalance());
        } else {
            System.out.println("Account not found.");
        }
    }

    /** Withdraw money from an account */
    public void withdraw(String accountNumber, double amount) {
        Account account = accountDAO.getAccountByNumber(accountNumber);
        if(account != null) {
            if(account.withdraw(amount)) {
                accountDAO.saveAccount(account); // update persistence
                System.out.println("Withdrew " + amount + ". New balance: " + account.getBalance());
            } else {
                System.out.println("Insufficient balance.");
            }
        } else {
            System.out.println("Account not found.");
        }
    }

    /** Get account balance */
    public double getBalance(String accountNumber) {
        Account account = accountDAO.getAccountByNumber(accountNumber);
        if(account != null) {
            return account.getBalance();
        } else {
            System.out.println("Account not found.");
            return -1;
        }
    }

    /** Check balance with PIN validation */
    public void checkBalance(String accountNumber, String pin) {
        Account account = accountDAO.getAccountByNumber(accountNumber);
        if (account != null) {
            if (account.validatePin(pin)) {
                System.out.println("Account Balance: " + account.getBalance());
            } else {
                System.out.println("Invalid PIN.");
            }
        } else {
            System.out.println("Account not found.");
        }
    }
}
