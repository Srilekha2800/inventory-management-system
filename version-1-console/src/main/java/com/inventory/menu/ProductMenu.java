package com.inventory.menu;

import java.util.Scanner;

import com.inventory.util.InputHelper;

public class ProductMenu
{
    private Scanner sc;

    public ProductMenu(Scanner sc) 
    {
        this.sc = sc;
    }
    public void start()
    {
        int choice;

        do {
            
            displayProductMenu();
            choice = InputHelper.readMenuChoice(sc);

            switch (choice) {
                case 1:
                    System.out.println("Add Product selected.");
                    
                    break;

                case 2:
                    System.out.println("View All Products selected.");
                    break;

                case 3:
                    System.out.println("Search Product selected.");
                    break;

                case 4:
                    System.out.println("Update Product Details selected.");
                    break;

                case 5:
                    System.out.println("Deactivate Product selected.");
                    break;

                case 6:
                    System.out.println("Returning to Main Menu....");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 6.");
            }

            System.out.println();
            

        } while (choice != 6);
        
    }

    public static void displayProductMenu()
    {
        System.out.println("========= Product Management Menu ==========");

        System.out.println("1.Add Product");
        System.out.println("2.View All Products");
        System.out.println("3.Search Product");
        System.out.println("4. Update Product Details");
        System.out.println("5. Deactivate Product");
        System.out.println("6. Back to Main Menu");

    }
}