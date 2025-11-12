package com.bank.cli.service;

import com.bank.cli.dao.userDAO;
import com.bank.cli.dao.AccountDAO;
import com.bank.cli.model.User;
import com.bank.cli.model.Account;

public class UserService {
    private userDAO userDAO = new userDAO();
    private AccountDAO accountDAO = new AccountDAO();

    // Register a new user and create an account
    public User registerUser(String username, String password, String name, String email, double initialDeposit) {
        if(userDAO.usernameExists(username)) {
            System.out.println("Username already exists!");
            return null;
        }

        // Create User
        String userId = "U" + System.currentTimeMillis(); // simple unique ID
        User user = new User(userId, username, password, name, email);
        userDAO.saveUser(user);

        // Create Account
        String accountNumber = "ACC" + System.currentTimeMillis(); // simple unique account number
        Account account = new Account(accountNumber, userId);
        account.deposit(initialDeposit);
        accountDAO.saveAccount(account);

        System.out.println("User registered and account created: " + accountNumber + " | Balance: " + account.getBalance());
        return user;
    }

    // Login
    public User login(String username, String password) {
        User user = userDAO.login(username, password);
        if(user == null) {
            System.out.println("Invalid username or password!");
        } else {
            System.out.println("Login successful. Welcome, " + user.getName());
        }
        return user;
    }

    // View Accounts
    public void viewAccounts(User user) {
        accountDAO.getAccountsByUserId(user.getId()).forEach(a -> {
            System.out.println("Account: " + a.getAccountNumber() + " | Balance: " + a.getBalance());
        });
    }

    // Deposit money into an account
    public void deposit(String accountNumber, double amount) {
        Account account = accountDAO.getAccountByNumber(accountNumber);
        if(account != null) {
            account.deposit(amount);
            accountDAO.saveAccount(account); // overwrite file with updated account list
            System.out.println("Deposited " + amount + ". New balance: " + account.getBalance());
        } else {
            System.out.println("Account not found.");
        }
    }
}
