package com.bank.cli;

import com.bank.cli.model.User;
import com.bank.cli.service.UserService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        UserService service = new UserService();
        Scanner sc = new Scanner(System.in);
        User currentUser = null;

        while(true) {
            System.out.println("\n=== Banking CLI ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. View Accounts");
            System.out.println("4. Deposit");
            System.out.println("5. Exit");
            System.out.print("Select option: ");
            int option = Integer.parseInt(sc.nextLine());

            switch(option) {
                case 1:
                    System.out.print("Username: ");
                    String username = sc.nextLine();
                    System.out.print("Password: ");
                    String password = sc.nextLine();
                    System.out.print("Full Name: ");
                    String name = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Initial Deposit: ");
                    double deposit = Double.parseDouble(sc.nextLine());
                    currentUser = service.registerUser(username, password, name, email, deposit);
                    break;
                case 2:
                    System.out.print("Username: ");
                    String u = sc.nextLine();
                    System.out.print("Password: ");
                    String p = sc.nextLine();
                    currentUser = service.login(u, p);
                    break;
                case 3:
                    if(currentUser != null) {
                        service.viewAccounts(currentUser);
                    } else {
                        System.out.println("Login first!");
                    }
                    break;
                case 4:
                    if(currentUser != null) {
                        System.out.print("Enter account number: ");
                        String acc = sc.nextLine();
                        System.out.print("Amount to deposit: ");
                        double amt = Double.parseDouble(sc.nextLine());
                        service.deposit(acc, amt);
                    } else {
                        System.out.println("Login first!");
                    }
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid option");
            }
        }
    }
}
