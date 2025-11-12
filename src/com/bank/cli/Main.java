package com.bank.cli;

import com.bank.cli.model.User;
import com.bank.cli.service.UserService;
import java.util.Scanner;
import java.util.List;
import com.bank.cli.model.Account;

public class Main {
    public static void main(String[] args) {
        UserService service = new UserService();
        Scanner sc = new Scanner(System.in);
        User currentUser = null;

        while(true) {
            System.out.println("\n=== Banking CLI ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Select option: ");
            int option = Integer.parseInt(sc.nextLine());

            switch(option) {
                case 1:
                    System.out.print("Full Name: ");
                    String name = sc.nextLine();
                    System.out.print("Password: ");
                    String password = sc.nextLine();
                    System.out.print("PIN for your new account: ");
                    String pin = sc.nextLine();
                    System.out.print("Initial Deposit: ");
                    double deposit = Double.parseDouble(sc.nextLine());
                    currentUser = service.registerUser(password, name, pin, deposit);
                    break;
                case 2:
                    System.out.print("Full Name: ");
                    String u = sc.nextLine();
                    System.out.print("Password: ");
                    String p = sc.nextLine();
                    currentUser = service.login(u, p);
                    if (currentUser != null) {
                        accountMenu(currentUser, service, sc);
                    }
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid option");
            }
        }
    }

    public static void accountMenu(User user, UserService service, Scanner sc) {
        while (true) {
            System.out.println("\n=== Account Menu ===");
            System.out.println("1. Select Account");
            System.out.println("2. Create New Account");
            System.out.println("3. Logout");
            System.out.print("Select option: ");
            int option = Integer.parseInt(sc.nextLine());

            switch (option) {
                case 1:
                    List<Account> accounts = service.getAccountsByUserId(user.getId());
                    if (accounts.isEmpty()) {
                        System.out.println("No accounts found. Please create one.");
                        break;
                    }
                    System.out.println("\nSelect an account:");
                    for (int i = 0; i < accounts.size(); i++) {
                        System.out.println((i + 1) + ". " + accounts.get(i).getAccountNumber());
                    }
                    System.out.print("Select option: ");
                    int accountIndex = Integer.parseInt(sc.nextLine()) - 1;
                    if (accountIndex >= 0 && accountIndex < accounts.size()) {
                        transactionMenu(accounts.get(accountIndex), service, sc);
                    } else {
                        System.out.println("Invalid selection.");
                    }
                    break;
                case 2:
                    System.out.print("Create a PIN for your new account: ");
                    String pin = sc.nextLine();
                    System.out.print("Initial Deposit: ");
                    double deposit = Double.parseDouble(sc.nextLine());
                    service.createAccount(user.getId(), pin, deposit);
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid option");
            }
        }
    }

    public static void transactionMenu(Account account, UserService service, Scanner sc) {
        while (true) {
            System.out.println("\n=== Transaction Menu for Account: " + account.getAccountNumber() + " ===");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Back to Account Menu");
            System.out.print("Select option: ");
            int option = Integer.parseInt(sc.nextLine());

            switch (option) {
                case 1:
                    System.out.print("Enter PIN: ");
                    String pin = sc.nextLine();
                    service.checkBalance(account.getAccountNumber(), pin);
                    break;
                case 2:
                    System.out.print("Amount to deposit: ");
                    double amount = Double.parseDouble(sc.nextLine());
                    service.deposit(account.getAccountNumber(), amount);
                    break;
                case 3:
                    System.out.print("Amount to withdraw: ");
                    double withdrawAmount = Double.parseDouble(sc.nextLine());
                    System.out.print("Enter PIN: ");
                    String withdrawPin = sc.nextLine();
                    service.withdraw(account.getAccountNumber(), withdrawAmount, withdrawPin);
                    break;
                case 4:
                    System.out.print("Enter destination account number: ");
                    String toAccount = sc.nextLine();
                    System.out.print("Amount to transfer: ");
                    double transferAmount = Double.parseDouble(sc.nextLine());
                    System.out.print("Enter PIN for source account: ");
                    String transferPin = sc.nextLine();
                    service.transferFunds(account.getAccountNumber(), toAccount, transferAmount, transferPin);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid option");
            }
        }
    }
}
