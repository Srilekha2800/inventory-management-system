
package com.inventory.menu;

import java.util.Scanner;

import com.inventory.util.InputHelper;

public class UserMenu {

    private Scanner sc;

    public UserMenu(Scanner sc) {
        this.sc = sc;
    }

    public void start() {

        int choice;

        do {
            displayUserMenu();

            choice = InputHelper.readMenuChoice(sc);

            switch (choice) {

                case 1:
                    System.out.println("Add Employee selected.");
                    break;

                case 2:
                    System.out.println("View All Users selected.");
                    break;

                case 3:
                    System.out.println("Deactivate User selected.");
                    break;

                case 4:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice. Enter a number between 1 and 4.");
            }

            System.out.println();

        } while (choice != 4);
    }

    private void displayUserMenu() {

        System.out.println("========== USER MANAGEMENT ==========");
        System.out.println("1. Add Employee");
        System.out.println("2. View All Users");
        System.out.println("3. Deactivate User");
        System.out.println("4. Back to Main Menu");
    }
}
