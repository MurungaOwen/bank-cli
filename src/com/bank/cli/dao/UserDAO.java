package com.bank.cli.dao;

import com.bank.cli.model.User;
import java.io.*;
import java.util.*;

public class UserDAO {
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

    /** Find a user by name */
    public User findUserByName(String name) {
        return getAllUsers().stream()
                .filter(u -> u.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    /** Authenticate a user by name and password */
    public User findUserByNameAndPassword(String name, String password) {
        return getAllUsers().stream()
                .filter(u -> u.getName().equals(name) && u.getPassword().equals(password))
                .findFirst()
                .orElse(null);
    }

    /** Check if name already exists */
    public boolean nameExists(String name) {
        return getAllUsers().stream()
                .anyMatch(u -> u.getName().equalsIgnoreCase(name));
    }
}
