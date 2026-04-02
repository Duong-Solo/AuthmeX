package com.authsystem.commands;

import java.util.Scanner;

public class RegisterCommand {
    private String username;
    private String password;
    private String confirmPassword;

    public void register() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter username: ");
        username = scanner.nextLine();
        System.out.print("Enter password: ");
        password = scanner.nextLine();
        System.out.print("Confirm password: ");
        confirmPassword = scanner.nextLine();

        if (password.equals(confirmPassword)) {
            System.out.println("Registration successful for user: " + username);
            // Logic to save the user in the system goes here
        } else {
            System.out.println("Passwords do not match. Please try again.");
        }
        scanner.close();
    }
}