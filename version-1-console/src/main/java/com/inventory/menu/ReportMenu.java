
package com.inventory.menu;

import java.util.Scanner;

import com.inventory.util.InputHelper;

public class ReportMenu {

    private Scanner sc;

    public ReportMenu(Scanner sc) {
        this.sc = sc;
    }

    public void start() {

        int choice;

        do {
            displayReportMenu();

            choice = InputHelper.readMenuChoice(sc);

            switch (choice) {

                case 1:
                    System.out.println("Product Count Report selected.");
                    break;

                case 2:
                    System.out.println("Category Count Report selected.");
                    break;

                case 3:
                    System.out.println("Low Stock Products Report selected.");
                    break;

                case 4:
                    System.out.println("Inventory Value Report selected.");
                    break;

                case 5:
                    System.out.println("Stock Movement History Report selected.");
                    break;

                case 6:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice. Enter a number between 1 and 6.");
            }

            System.out.println();

        } while (choice != 6);
    }

    private void displayReportMenu() {

        System.out.println("========== REPORTS ==========");
        System.out.println("1. Product Count");
        System.out.println("2. Category Count");
        System.out.println("3. Low Stock Products");
        System.out.println("4. Inventory Value");
        System.out.println("5. Stock Movement History");
        System.out.println("6. Back to Main Menu");
    }
}
