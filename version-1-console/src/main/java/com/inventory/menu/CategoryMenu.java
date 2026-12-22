
package com.inventory.menu;

import com.inventory.model.Category;
import com.inventory.service.CategoryService;
import com.inventory.dao.CategoryDAO;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class CategoryMenu {

    private final Scanner scanner;
    private final CategoryService categoryService;

    public CategoryMenu(Scanner scanner) {
        this.scanner = scanner;

        this.categoryService =
            new CategoryService(new CategoryDAO());
    }

    public void showMenu() {

        while (true) {

            System.out.println("\n===== CATEGORY MANAGEMENT =====");
            System.out.println("1. Add Category");
            System.out.println("2. View Categories");
            System.out.println("3. Search Category");
            System.out.println("4. Update Category");
            System.out.println("5. Deactivate Category");
            System.out.println("6. Back");

            System.out.print("Enter choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1" -> addCategory();

                case "2" -> viewCategories();

                case "3" -> searchCategory();

                case "4" -> updateCategory();

                case "5" -> deactivateCategory();

                case "6" -> {
                    return;
                }

                default -> System.out.println(
                    "Invalid menu choice."
                );
            }
        }
    }


    private void addCategory() {

        try {

            System.out.print("Enter category name: ");
            String name = scanner.nextLine();

            System.out.print("Enter description: ");
            String description = scanner.nextLine();

            int generatedId =
                categoryService.addCategory(name, description);

            System.out.println("Category added successfully!");
            System.out.println("Generated ID: " + generatedId);

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());

        } catch (SQLException e) {

            System.out.println("Database operation failed.");
            e.printStackTrace();
        }
    }


    private void viewCategories() {

        try {

            List<Category> categories =
                categoryService.getAllCategories();

            if (categories.isEmpty()) {
                System.out.println("No active categories found.");
                return;
            }

            for (Category category : categories) {
                System.out.println(category);
            }

        } catch (SQLException e) {

            System.out.println("Unable to retrieve categories.");
            e.printStackTrace();
        }
    }


    private void searchCategory() {

        try {

            System.out.print("Enter category ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            Category category =
                categoryService.getCategoryById(id);

            System.out.println(category);

        } catch (NumberFormatException e) {

            System.out.println("Enter a valid integer ID.");

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());

        } catch (SQLException e) {

            System.out.println("Database operation failed.");
            e.printStackTrace();
        }
    }


    private void updateCategory() {

        try {

            System.out.print("Enter category ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter new category name: ");
            String name = scanner.nextLine();

            System.out.print("Enter new description: ");
            String description = scanner.nextLine();

            boolean updated =
                categoryService.updateCategory(id, name, description);

            if (updated) {
                System.out.println("Category updated successfully!");
            } else {
                System.out.println("Category was not updated.");
            }

        } catch (NumberFormatException e) {

            System.out.println("Enter a valid integer ID.");

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());

        } catch (SQLException e) {

            System.out.println("Database operation failed.");
            e.printStackTrace();
        }
    }


    private void deactivateCategory() {

        try {

            System.out.print("Enter category ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            boolean deactivated =
                categoryService.deactivateCategory(id);

            if (deactivated) {
                System.out.println("Category deactivated successfully!");
            } else {
                System.out.println("Category was not deactivated.");
            }

        } catch (NumberFormatException e) {

            System.out.println("Enter a valid integer ID.");

        } catch (IllegalArgumentException |
                 IllegalStateException e) {

            System.out.println(e.getMessage());

        } catch (SQLException e) {

            System.out.println("Database operation failed.");
            e.printStackTrace();
        }
    }
}
