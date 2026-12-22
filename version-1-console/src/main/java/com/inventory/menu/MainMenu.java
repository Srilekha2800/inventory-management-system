
package com.inventory.menu;

import java.util.Scanner;

import com.inventory.util.InputHelper;

public class MainMenu {

    private Scanner sc;

    public MainMenu(Scanner sc)
    {
        this.sc = sc;
    }
    public void start()
    {
        int choice;

        
        do {
            
            displayMenu();
            choice = InputHelper.readMenuChoice(sc);

            switch (choice) {
                case 1:
                    ProductMenu productMenu = new ProductMenu(sc);
                    productMenu.start();
                    break;

                case 2:
                    CategoryMenu categoryMenu = new CategoryMenu(sc);
                    categoryMenu.showMenu();
                    break;

                case 3:
                    InventoryMenu inventoryMenu = new InventoryMenu(sc);
                    inventoryMenu.start();
                    break;

                case 4:
                    UserMenu userMenu = new UserMenu(sc);
                    userMenu.start();
                    break;

                case 5:
                    ReportMenu reportMenu = new ReportMenu(sc);
                    reportMenu.start();
                    break;

                case 6:
                    System.out.println("Exiting Inventory Management System. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 6.");
            }

            System.out.println();
            

        } while (choice != 6);

        sc.close();
    }

    public static void displayMenu() {

        System.out.println("========================================");
        System.out.println("       INVENTORY MANAGEMENT SYSTEM");
        System.out.println("========================================");
        System.out.println("1. Product Management");
        System.out.println("2. Category Management");
        System.out.println("3. Inventory Management");
        System.out.println("4. User Management");
        System.out.println("5. Reports");
        System.out.println("6. Exit");
        System.out.println("========================================");
    }
}
