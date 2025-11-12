package com.bank.cli.dao;

import com.bank.cli.model.Account;
import java.io.*;
import java.util.*;

public class AccountDAO {
    private static final String FILE_PATH = "accounts.dat";
    public void saveAccount(Account account) {
        List<Account> accounts = getAllAccounts();
        accounts.removeIf(a -> a.getAccountNumber().equals(account.getAccountNumber()));
        accounts.add(account);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(accounts);
        } catch (IOException e) { e.printStackTrace(); }
    }

    public List<Account> getAllAccounts() {
        File file = new File(FILE_PATH);
        if(!file.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH))) {
            return (List<Account>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public Account getAccountByNumber(String accountNumber) {
        return getAllAccounts().stream()
                .filter(a -> a.getAccountNumber().equals(accountNumber))
                .findFirst()
                .orElse(null);
    }

    public List<Account> getAccountsByUserId(String userId) {
        List<Account> result = new ArrayList<>();
        for(Account a : getAllAccounts()) {
            if(a.getUserId().equals(userId)) result.add(a);
        }
        return result;
    }
}
