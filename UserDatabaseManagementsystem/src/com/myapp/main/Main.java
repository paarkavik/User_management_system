package com.myapp.main;

import java.util.Scanner;
import com.myapp.model.User;
import com.myapp.service.UserService;
import com.myapp.exception.CustomException;
import com.myapp.util.ConsoleColors;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserService userService = new UserService();

        while (true) {
            System.out.println(ConsoleColors.CYAN_BOLD + "\n===== USER DATABASE MANAGEMENT SYSTEM =====" + ConsoleColors.RESET);
            System.out.println(ConsoleColors.PURPLE_BOLD+"1. Register"+ ConsoleColors.RESET);
            System.out.println(ConsoleColors.PURPLE_BOLD+"2. Login"+ ConsoleColors.RESET);
            System.out.println(ConsoleColors.PURPLE_BOLD+"3. Update"+ ConsoleColors.RESET);
            System.out.println(ConsoleColors.PURPLE_BOLD+"4. Delete"+ ConsoleColors.RESET);
            System.out.println(ConsoleColors.PURPLE_BOLD+"5. Exit"+ ConsoleColors.RESET);
            System.out.print( ConsoleColors.GREEN+"Enter your choice: "+ ConsoleColors.RESET);

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: // Register
                    try {
                        System.out.print(ConsoleColors.CYAN+"Enter Name: "+ ConsoleColors.RESET);
                        String name = sc.nextLine();
                        System.out.print(ConsoleColors.CYAN+"Enter Email: "+ ConsoleColors.RESET);
                        String email = sc.nextLine();
                        System.out.print(ConsoleColors.CYAN+"Enter Password: "+ ConsoleColors.RESET);
                        String pass = sc.nextLine();
                        System.out.print(ConsoleColors.CYAN+"Enter DOB (YYYY-MM-DD): "+ ConsoleColors.RESET);
                        String dob = sc.nextLine();
                        System.out.print(ConsoleColors.CYAN+"Enter Age: "+ ConsoleColors.RESET);
                        int age = Integer.parseInt(sc.nextLine());
                        System.out.print(ConsoleColors.CYAN+"Enter Aadhar: "+ ConsoleColors.RESET);
                        String aadhar = sc.nextLine();
                        System.out.print(ConsoleColors.CYAN+"Enter Phone: "+ ConsoleColors.RESET);
                        String phone = sc.nextLine();
                        System.out.print(ConsoleColors.CYAN+"Enter Address: "+ ConsoleColors.RESET);
                        String address = sc.nextLine();

                        User user = new User(name, email, pass, dob, age, aadhar, phone, address);
                        userService.register(user);
                    } catch (CustomException e) {
                        System.out.println(ConsoleColors.RED_BOLD + e.getMessage() + ConsoleColors.RESET);
                    }
                    break;

                case 2: // Login
                    try {
                        System.out.print("Enter Email: ");
                        String loginEmail = sc.nextLine();
                        System.out.print("Enter Password: ");
                        String loginPass = sc.nextLine();

                        userService.login(loginEmail, loginPass);
                    } catch (CustomException e) {
                        System.out.println(ConsoleColors.RED_BOLD + e.getMessage() + ConsoleColors.RESET);
                    }
                    break;

                case 3: // Update
                    try {
                        System.out.print("Enter your Email: ");
                        String updateEmail = sc.nextLine();
                        System.out.print("Enter your Password: ");
                        String updatePass = sc.nextLine();

                        userService.update(updateEmail, updatePass, sc);
                    } catch (CustomException e) {
                        System.out.println(ConsoleColors.RED_BOLD + e.getMessage() + ConsoleColors.RESET);
                    }
                    break;

                case 4: // Delete
                    try {
                        System.out.print("Enter your Email: ");
                        String delEmail = sc.nextLine();
                        System.out.print("Enter your Password: ");
                        String delPass = sc.nextLine();

                        userService.delete(delEmail, delPass);
                    } catch (CustomException e) {
                        System.out.println(ConsoleColors.RED_BOLD + e.getMessage() + ConsoleColors.RESET);
                    }
                    break;

                case 5: // Exit
                    System.out.println(ConsoleColors.GREEN_BOLD + "👋 Exiting... Thank you!" + ConsoleColors.RESET);
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println(ConsoleColors.RED_BOLD + "⚠️ Invalid choice! Try again." + ConsoleColors.RESET);
            }
        }
    }
}
