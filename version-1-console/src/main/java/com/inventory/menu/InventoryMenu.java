
package com.inventory.menu;

import java.util.Scanner;

import com.inventory.util.InputHelper;

public class InventoryMenu {

    private Scanner sc;

    public InventoryMenu(Scanner sc) {
        this.sc = sc;
    }

    public void start() {

        int choice;

        do {
            displayInventoryMenu();

            choice = InputHelper.readMenuChoice(sc);
            switch (choice) {

                case 1:
                    System.out.println("Stock In selected.");
                    break;

                case 2:
                    System.out.println("Stock Out selected.");
                    break;

                case 3:
                    System.out.println("View Current Stock selected.");
                    break;

                case 4:
                    System.out.println("View Stock Transaction History selected.");
                    break;

                case 5:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice. Enter a number between 1 and 5.");
            }

            System.out.println();

        } while (choice != 5);
    }

    private void displayInventoryMenu() {

        System.out.println("========== INVENTORY MANAGEMENT ==========");
        System.out.println("1. Stock In");
        System.out.println("2. Stock Out");
        System.out.println("3. View Current Stock");
        System.out.println("4. View Stock Transaction History");
        System.out.println("5. Back to Main Menu");
    }
}
