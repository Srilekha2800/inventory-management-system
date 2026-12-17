
package com.inventory.menu;

import java.util.Scanner;

public class CategoryMenu {

    private Scanner sc;

    public CategoryMenu(Scanner sc) {
        this.sc = sc;
    }

    public void start() {

        int choice;

        do {
            displayCategoryMenu();

            choice = InputHelper.readMenuChoice(sc);

            switch (choice) {

                case 1:
                    System.out.println("Add Category selected.");
                    break;

                case 2:
                    System.out.println("View All Categories selected.");
                    break;

                case 3:
                    System.out.println("Update Category selected.");
                    break;

                case 4:
                    System.out.println("Deactivate Category selected.");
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

    private void displayCategoryMenu() {

        System.out.println("========== CATEGORY MANAGEMENT ==========");
        System.out.println("1. Add Category");
        System.out.println("2. View All Categories");
        System.out.println("3. Update Category");
        System.out.println("4. Deactivate Category");
        System.out.println("5. Back to Main Menu");
    }
}
