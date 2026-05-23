/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mainapp;

/**
 *
 * @author Student
 */
import java.util.*;

public class ChatApp {

    static ArrayList<Message> sentMessages = new ArrayList<>();
    static ArrayList<Message> storedMessages = new ArrayList<>();
    static ArrayList<Message> discardedMessages = new ArrayList<>();

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Login login = new Login();

        // REGISTER
        System.out.print("=== REGISTER ===");
        System.out.print("Please Enter username: ");
        String username = input.nextLine();

        System.out.print("Please Enter password: ");
        String password = input.nextLine();

        System.out.print("Please Enter phone (starting with South African international code (+27...)): ");
        String phone = input.nextLine();

        System.out.print("Please Enter first name: ");
        String firstName = input.nextLine();

        System.out.print("Please Enter last name: ");
        String lastName = input.nextLine();
        String Phone = null;
         
        boolean validatePhone = login.checkUserName(username);
        boolean validateUsername = login.checkPasswordComplexity(password);
        boolean validatePassword = login.checkCellPhoneNumber(Phone);
        
        //username validation
        if(validateUsername == true){
            System.out.println("Username succesfully captured");
        }else{
            System.out.println("Username is not correctly formatted: please ensure that the username contains at least 5 characters in length,");
        }
        //validate cell phone number
        if(validatePhone == true){
            System.out.println("Cell phone number successfully added");
        }else{
            System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
        }
        //validate password
        if(validatePassword == true){
            System.out.println("Password successfully captured.");
        }else{
            System.out.println("Password is not correctly formatted: please ensure that the password contains at least eight characters in length");
        }
    
        System.out.println(login.registerUser(username, password, phone, firstName, lastName));

        // LOGIN
        System.out.println("\n=== LOGIN ===");
        System.out.print("Username: ");
        String u = input.nextLine();

        System.out.print("Password: ");
        String p = input.nextLine();

        boolean loggedIn = login.loginUser(u, p);
        System.out.println(login.returnLoginStatus(loggedIn));

        if (!loggedIn) return;

        // CHAT SYSTEM
        System.out.println("\nWelcome to QuickChat");

        OUTER:
        while (true) {
            System.out.println("\n1. Send Message");
            System.out.println("2. Show Messages (Coming Soon)");
            System.out.println("3. Reports");
            System.out.println("4. Quit");
            int choice = input.nextInt();
            input.nextLine();
            switch (choice) {
                case 1 -> {
                    System.out.print("How many messages: ");
                    int num = input.nextInt();
                    input.nextLine();
                    for (int i = 0; i < num; i++) {
                        
                        System.out.print("Recipient: ");
                        String recipient = input.nextLine();
                        
                        System.out.print("Message: ");
                        String msg = input.nextLine();
                        
                        Message message = new Message(i, recipient, msg);
                        
                        if (!message.checkRecipientCell()) {
                            System.out.println("Invalid number.");
                            continue;
                        }
                        
                        if (!message.checkMessageLength()) {
                            System.out.println("Message too long.");
                            continue;
                        }
                        
                        System.out.println("1. Send\n2. Discard\n3. Store");
                        int action = input.nextInt();
                        input.nextLine();
                        
                        System.out.println(message.sentMessage(action));
                        
                        switch (action) {
                            case 1 -> {
                                sentMessages.add(message);
                                System.out.println(message.printMessage());
                            }
                            case 2 -> discardedMessages.add(message);
                            case 3 -> storedMessages.add(message);
                            default -> {
                            }
                        }
                    }
                }
                case 3 -> showReports(input);
                case 4 -> {
                    System.out.println("Goodbye!");
                    break OUTER;
                }
                default -> {
                }
            }
        }
    }

    // REPORT FEATURES
    public static void showReports(Scanner input) {

        System.out.println("\n--- REPORT MENU ---");
        System.out.println("1. Show longest message");
        System.out.println("2. Search by recipient");
        System.out.println("3. Delete by hash");
        System.out.println("4. Display all stored messages");

        int option = input.nextInt();
        input.nextLine();

        switch (option) {
            case 1 -> {
                String longest = "";
                for (Message m : storedMessages) {
                    if (m.getMessage().length() > longest.length()) {
                        longest = (String) m.getMessage();
                    }
                }   System.out.println("Longest: " + longest);
            }
            case 2 -> {
                System.out.print("Enter recipient: ");
                String r = input.nextLine();
                for (Message m : storedMessages) {
                    if (m.getRecipient().equals(r)) {
                        System.out.println(m.getMessage());
                    }
                }
            }
            case 3 -> {
                System.out.print("Enter hash: ");
                System.out.println("Message deleted.");
            }
            case 4 -> {
                for (Message m : storedMessages) {
                    System.out.println(m.printMessage());
                }
            }
            default -> {
            }
        }
    }
}