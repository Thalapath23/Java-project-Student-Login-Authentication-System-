package com.studentlogin;

import com.studentlogin.dao.StudentDAO;
import com.studentlogin.model.Student;

import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();

    public static void main(String[] args) {

        boolean running = true;

        while (running) {
            System.out.println("\n===== STUDENT LOGIN SYSTEM =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Update Password");
            System.out.println("4. Delete Account");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    register();
                    break;
                case "2":
                    login();
                    break;
                case "3":
                    updatePassword();
                    break;
                case "4":
                    deleteAccount();
                    break;
                case "5":
                    running = false;
                    System.out.println("Exiting system...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    private static void register() {
        System.out.println("\n--- Register ---");

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter Username: ");
        String username = scanner.nextLine();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        if (name.isEmpty() || email.isEmpty() || username.isEmpty() || password.isEmpty()) {
            System.out.println("All fields are required!");
            return;
        }

        Student student = new Student(name, email, username, password);

        if (studentDAO.registerStudent(student)) {
            System.out.println("Registration Successful!");
        } else {
            System.out.println("Registration Failed!");
        }
    }

    private static void login() {
        System.out.println("\n--- Login ---");

        System.out.print("Enter Username: ");
        String username = scanner.nextLine();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        Student student = studentDAO.validateLogin(username, password);

        if (student != null) {
            System.out.println("Login Successful! Welcome " + student.getName());
        } else {
            System.out.println("Invalid Username or Password!");
        }
    }

    private static void updatePassword() {
        System.out.println("\n--- Update Password ---");

        System.out.print("Enter Username: ");
        String username = scanner.nextLine();

        System.out.print("Enter New Password: ");
        String newPassword = scanner.nextLine();

        if (newPassword.isEmpty()) {
            System.out.println("Password cannot be empty!");
            return;
        }

        if (studentDAO.updatePassword(username, newPassword)) {
            System.out.println("Password Updated Successfully!");
        } else {
            System.out.println("Update Failed! Check Username.");
        }
    }

    private static void deleteAccount() {
        System.out.println("\n--- Delete Account ---");

        System.out.print("Enter Username: ");
        String username = scanner.nextLine();

        if (studentDAO.deleteStudent(username)) {
            System.out.println("Account Deleted Successfully!");
        } else {
            System.out.println("Delete Failed! Username not found.");
        }
    }
}