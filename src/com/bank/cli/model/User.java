package com.bank.cli.model;

import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String password;  // login password
    private String name;      // full name

    public User(String id, String password, String name) {
        this.id = id;
        this.password = password;
        this.name = name;
    }

    // Getters
    public String getId() { return id; }
    public String getPassword() { return password; }
    public String getName() { return name; }

    // Setters
    public void setPassword(String password) { this.password = password; }
    public void setName(String name) { this.name = name; }
}
