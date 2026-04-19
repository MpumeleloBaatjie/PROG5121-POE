/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author baatj
 */
//Importing the scanner class and array list class//
import java.util.ArrayList;
import java.util.Scanner;


class Register {

//Store all app user's information as many peole may register//
    static ArrayList<String> usernames = new ArrayList<>();
    static ArrayList<String> passwords = new ArrayList<>();
    static ArrayList<String> phoneNumbers = new ArrayList<>();

    //This method returns if the username meets requirements//
    public static boolean checkUsername(String username) {
        return username.length() <= 5 && username.contains("_");
    }

    //Returning if password meets requirments//
    public static boolean checkPasswordComplexity(String password) {
        boolean lengthCheck = password.length() >= 8;
        boolean hasUpper = password.matches(".*[A-Z].*");
        boolean hasNumber = password.matches(".*\\d.*");
        boolean hasSpecial = password.matches(".*[^a-zA-Z0-9].*");

        return lengthCheck && hasUpper && hasNumber && hasSpecial;
    }

    //checking if phone numbers meets requirements//
    public static boolean checkCellPhoneNumber(String phone) {
        return phone.matches("^\\+27\\d{9}$");
    }

    // Register method//
    public static String registerUser(Scanner sc) {
    //Declaring all varibles needed for method//
        String username;
        String password;
        String phone;
        
        
        // Username loop//
        do {
            //Username complexity conditions should be met or it will loop//
            System.out.print("\nEnter username (Should be no more than 5 characters and must contain an underscore('_')): ");
            username = sc.nextLine();

            if (!checkUsername(username)) {
                System.out.println("\nInvalid username. ");
                continue;
            }
               
            if (usernames.contains(username)) {
                System.out.println("Username already exists.");
                username = ""; // force loop until creates a non-existent username//
            }

        } while (username.equals(""));

        //Capturing user password//
        do {
            //This will loop until user enters a password that meets instructed requirements//
            System.out.print("Enter password (Password should have at least 8 chararecters, a capital letter, a number and a special character): ");
            password = sc.nextLine();

            if (!checkPasswordComplexity(password)) {
                System.out.println("Password is not correctly formatted; please ensure that the password containsat least eight characters, a capital letter, a number and a special character.");
            }

        } while (!checkPasswordComplexity(password));

        // Capturing user cellphone number//
        do {
            System.out.print("Enter phone (+27XXXXXXXXX): ");
            phone = sc.nextLine();

            if (!checkCellPhoneNumber(phone)) {
                System.out.println("Cellphone number incorrectly formatted or does not contain international code.");
            }
        } while (!checkCellPhoneNumber(phone));

        // Storing user on to the app memory//
        usernames.add(username);
        passwords.add(password);
        phoneNumbers.add(phone);

        return "Registration successful!";
    }
}
