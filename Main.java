/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

/**
 *
 * @author baatj
 */
import java.util.Scanner;
//Calling all classes and methods in the main method//
public class Main {

    public static void main(String[] args) {
        //CHAT APP HOME PAGE//
    System.out.println("**************************************************************************");
    System.out.println("=======😎😎WELCOME TO CHIT CHAT😎😎=======   \n====📱SOUTH AFRICA'S FAVOURATE MESSENGER📱====");
    System.out.println("**************************************************************************");
        Scanner sc = new Scanner(System.in);
        String choice;

        //Giving user option//
        do {
            System.out.println("--- MENU ---");
            System.out.println("1. Register a CHIT CHAT account");
            System.out.println("2. Login to my CHIT CHAT account");
            System.out.println("3. Exit CHIT CHAT");
            System.out.print("\n__________________\nChoose an option(1-3): ");
            choice = sc.nextLine();
            System.out.println("\n_________________________\n");

            if (choice.equals("1")) {
                // Calling register class//
                String result = Register.registerUser(sc);
                System.out.println(result);
            }

            else if (choice.equals("2")) {
                // Calling login class loop//
                Login.loginLoop(sc);
            }

            else if (choice.equals("3")) {
                System.out.println("====GOODBYE====\nTHANK YOU FOR USING CHIT CHAT!");
            }

            else {
                System.out.println("INVALID OPTION");
            }

        } while (!choice.equals("3"));
    }
}

