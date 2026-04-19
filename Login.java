/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;
//importing scanner class//
import java.util.Scanner;

/**
 *
 * @author baatj
 */
class Login {
 
    
    //Checking successfull login//                                            
    public static boolean loginUser(String username, String password) {

        for (int i = 0; i < Register.usernames.size(); i++) {
            if (Register.usernames.get(i).equals(username) &&
                Register.passwords.get(i).equals(password)) {
                
                return true;
            }
        }
        return false;
    }

    public static String returnLoginStatus(boolean status) {
        if (status) {
            return "Login successful!";
        } else {
            return "Invalid username or password.";
        }
    }

    // Login loop method//
    public static void loginLoop(Scanner sc) {

        String username;
        String password;
        boolean success = false;

        do {
            System.out.print("Enter username: ");
            username = sc.nextLine();

            System.out.print("Enter password: ");
            password = sc.nextLine();

            success = loginUser(username, password);

            System.out.println(returnLoginStatus(success));

            if (!success) {
                System.out.println("Try again.\n");
            }

        } while (!success);
    }
}
