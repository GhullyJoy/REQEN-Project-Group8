package org.example;

import java.util.List;
import java.util.Scanner;

public class AccountLoginApp {
    private static final List<Account> ACCOUNTS = List.of(
            new Account("user1", "pass1", "user1@ev-network.com", "Alex Huber"),
            new Account("user2", "pass2", "user2@ev-network.com", "Mia Bauer"),
            new Account("user3", "pass3", "user3@ev-network.com", "Leon Wagner"),
            new Account("user4", "pass4", "user4@ev-network.com", "Emma Gruber"),
            new Account("user5", "pass5", "user5@ev-network.com", "Noah Pichler")
    );

    public static Account login(String username, String password) {
        for (Account account : ACCOUNTS) {
            if (account.getUsername().equals(username) && account.checkPassword(password)) {
                return account;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Verfuegbare Accounts (5):");
        for (Account account : ACCOUNTS) {
            System.out.println("- " + account.getUsername());
        }

        System.out.print("\nUsername: ");
        String username = scanner.nextLine().trim();

        System.out.print("Password: ");
        String password = scanner.nextLine().trim();

        Account loggedIn = login(username, password);
        if (loggedIn != null) {
            System.out.println("Login erfolgreich! Willkommen, " + loggedIn.getFullName() + " (" + loggedIn.getEmail() + ")");
        } else {
            System.out.println("Login fehlgeschlagen. Username oder Passwort ist falsch.");
        }

        scanner.close();
    }
}