
package com.inventory;

import com.inventory.menu.CategoryMenu;

import java.util.Scanner;

public class CategoryModuleCheck {

    public static void main(String[] args) {

    try (Scanner scanner = new Scanner(System.in)) {

        CategoryMenu categoryMenu = new CategoryMenu(scanner);

        categoryMenu.showMenu();
    }
}
}
