package com.bank.cli.service;

import com.bank.cli.dao.UserDAO;
import com.bank.cli.dao.AccountDAO;
import com.bank.cli.model.User;
import com.bank.cli.model.Account;

public class UserService {
    private UserDAO userDAO = new UserDAO();
    private AccountDAO accountDAO = new AccountDAO();

    // Register a new user and create an account
    public User registerUser(String password, String name, String pin, double initialDeposit) {
        if(userDAO.nameExists(name)) {
            System.out.println("User with this name already exists!");
            return null;
        }

        // Create User
        String userId = "U" + System.currentTimeMillis(); // simple unique ID
        User user = new User(userId, password, name);
        userDAO.saveUser(user);

        // Create Account
        String accountNumber = "ACC" + System.currentTimeMillis(); // simple unique account number
        Account account = new Account(accountNumber, userId, pin);
        account.deposit(initialDeposit);
        accountDAO.saveAccount(account);

        System.out.println("User registered and account created: " + accountNumber + " | Balance: " + account.getBalance());
        return user;
    }

    // Login
    public User login(String name, String password) {
        User user = userDAO.findUserByNameAndPassword(name, password);
        if(user == null) {
            System.out.println("Invalid name or password!");
        } else {
            System.out.println("Login successful. Welcome, " + user.getName());
        }
        return user;
    }

    // Create a new account for a user
    public void createAccount(String userId, String pin, double initialDeposit) {
        String accountNumber = "ACC" + System.currentTimeMillis(); // simple unique account number
        Account account = new Account(accountNumber, userId, pin);
        account.deposit(initialDeposit);
        accountDAO.saveAccount(account);
        System.out.println("Account created: " + accountNumber + " | Balance: " + account.getBalance());
    }

    // Get all accounts for a user
    public java.util.List<Account> getAccountsByUserId(String userId) {
        return accountDAO.getAccountsByUserId(userId);
    }

    // Withdraw money from an account
    public void withdraw(String accountNumber, double amount, String pin) {
        Account account = accountDAO.getAccountByNumber(accountNumber);
        if (account != null) {
            if (account.validatePin(pin)) {
                if (account.withdraw(amount)) {
                    accountDAO.saveAccount(account);
                    System.out.println("Withdrew " + amount + ". New balance: " + account.getBalance());
                } else {
                    System.out.println("Insufficient balance.");
                }
            } else {
                System.out.println("Invalid PIN.");
            }
        } else {
            System.out.println("Account not found.");
        }
    }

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

    public void deposit(String accountNumber, double amount) {
        Account account = accountDAO.getAccountByNumber(accountNumber);
        if (account != null) {
            account.deposit(amount);
            accountDAO.saveAccount(account);
            System.out.println("Deposited " + amount + ". New balance: " + account.getBalance());
        } else {
            System.out.println("Account not found.");
        }
    }

    public void transferFunds(String fromAccountNumber, String toAccountNumber, double amount, String pin) {
        Account fromAccount = accountDAO.getAccountByNumber(fromAccountNumber);
        Account toAccount = accountDAO.getAccountByNumber(toAccountNumber);

        if (fromAccount == null) {
            System.out.println("Source account not found.");
            return;
        }
        if (toAccount == null) {
            System.out.println("Destination account not found.");
            return;
        }
        if (!fromAccount.validatePin(pin)) {
            System.out.println("Invalid PIN for source account.");
            return;
        }
        if (fromAccount.getBalance() < amount) {
            System.out.println("Insufficient funds in source account.");
            return;
        }

        fromAccount.withdraw(amount);
        toAccount.deposit(amount);

        accountDAO.saveAccount(fromAccount);
        accountDAO.saveAccount(toAccount);

        System.out.println("Transfer successful.");
        System.out.println("New balance for " + fromAccount.getAccountNumber() + ": " + fromAccount.getBalance());
        System.out.println("New balance for " + toAccount.getAccountNumber() + ": " + toAccount.getBalance());
    }
}
