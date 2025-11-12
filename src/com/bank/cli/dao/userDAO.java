package com.bank.cli.dao;

import com.bank.cli.model.User;
import java.io.*;
import java.util.*;

public class userDAO {
    private static final String FILE_PATH = "users.dat"; // file to store users

    /** Save a new user to file */
    public void saveUser(User user) {
        List<User> users = getAllUsers();
        users.add(user);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(users);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /** Load all users from file */
    public List<User> getAllUsers() {
        File file = new File(FILE_PATH);
        if(!file.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH))) {
            return (List<User>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    /** Find a user by username */
    public User getUserByUsername(String username) {
        return getAllUsers().stream()
                .filter(u -> u.getUsername().equalsIgnoreCase(username))
                .findFirst()
                .orElse(null);
    }

    /** Authenticate a user by username and password */
    public User login(String username, String password) {
        return getAllUsers().stream()
                .filter(u -> u.getUsername().equals(username) && u.getPassword().equals(password))
                .findFirst()
                .orElse(null);
    }

    /** Check if username already exists */
    public boolean usernameExists(String username) {
        return getAllUsers().stream()
                .anyMatch(u -> u.getUsername().equalsIgnoreCase(username));
    }
}
