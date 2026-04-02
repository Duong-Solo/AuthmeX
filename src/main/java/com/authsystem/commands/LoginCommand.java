package com.authsystem.commands;

import java.util.Scanner;

public class LoginCommand {
    private String username;
    private String password;

    public LoginCommand(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public boolean verifyCredentials() {
        // Replace with actual verification logic
        String expectedUsername = "user"; // Example
        String expectedPassword = "pass"; // Example

        return this.username.equals(expectedUsername) && this.password.equals(expectedPassword);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        LoginCommand login = new LoginCommand(username, password);

        if (login.verifyCredentials()) {
            System.out.println("Login successful!");
        } else {
            System.out.println("Invalid username or password.");
        }
        scanner.close();
    }
}