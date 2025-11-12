# Banking CLI Application

This is a simple command-line interface (CLI) application that simulates basic banking operations. It is built with Java and uses a file-based system to persist user and account data.

## Features

- **Customer Registration:** New users can register with their full name and a password.
- **Multiple Accounts:** A single user can own multiple bank accounts.
- **Secure Account Creation:** Each new account is secured with its own unique PIN.
- **User Authentication:** Users log in with their name and password to access their account portfolio.
- **Easy Account Selection:** After logging in, users are presented with a numbered list of their accounts and can easily select one to manage.
- **PIN-Protected Transactions:** All sensitive operations require the specific account's PIN for authorization.
- **Core Banking Operations:**
    - Check account balance.
    - Deposit funds into an account.
    - Withdraw funds from an account.
    - Transfer funds between any two accounts in the system.

## How to Compile and Run

### Prerequisites
- Java Development Kit (JDK) installed.

### Compilation
To compile the application, navigate to the root directory of the project and run the following command:

```bash
javac -d out/production/bank_cli src/com/bank/cli/Main.java src/com/bank/cli/dao/AccountDAO.java src/com/bank/cli/dao/UserDAO.java src/com/bank/cli/model/Account.java src/com/bank/cli/model/User.java src/com/bank/cli/service/AccountService.java src/com/bank/cli/service/UserService.java
```

### Running the Application
Once compiled, you can run the application with the following command:

```bash
java -cp out/production/bank_cli com.bank.cli.Main
```

## Application Workflow

This application is designed to be **account-centric**, mimicking the workflow of an ATM or a phone banking service.

1.  **Main Menu:** When you start the application, you have three options:
    - `1. Register`: Create a new customer profile.
    - `2. Login`: Access your existing profile.
    - `3. Exit`: Close the application.

2.  **Registration:**
    - You will be asked for your `Full Name` and a `Password`. The password is to secure your overall customer profile.
    - You will then be prompted to create a `PIN` and make an `Initial Deposit` for your very first bank account.

3.  **Login:**
    - To log in, you will enter the `Full Name` and `Password` you registered with.

4.  **Account Menu:**
    - After a successful login, you are taken to the **Account Menu**. This is your central hub.
    - You can choose to `Select Account` to see a numbered list of all your accounts. Simply enter the number of the account you wish to manage.
    - You can also choose to `Create New Account`, which will prompt you for a new PIN and an initial deposit for that account.

5.  **Transaction Menu:**
    - After selecting an account, you enter the **Transaction Menu**, where you can perform actions on that specific account.
    - To **Check Balance**, **Withdraw**, or **Transfer**, you will be required to enter the account's **PIN** to authorize the transaction.
    - You can perform deposits, withdrawals, and transfers before returning to the Account Menu to select a different account or log out.