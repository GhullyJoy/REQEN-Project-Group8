package org.example;

import java.util.Objects;

public class Account {
    private final String username;
    private final String password;
    private final String email;
    private final String fullName;

    public Account(String username, String password, String email, String fullName) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.fullName = fullName;
    }

    public boolean checkPassword(String password) {
        return Objects.equals(this.password, password);
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getFullName() {
        return fullName;
    }
}