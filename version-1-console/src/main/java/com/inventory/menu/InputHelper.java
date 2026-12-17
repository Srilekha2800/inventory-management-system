
package com.inventory.menu;

import java.util.Scanner;

public class InputHelper {

    public static int readMenuChoice(Scanner sc) {

        while (true) {

            System.out.print("Enter your choice: ");

            if (sc.hasNextInt()) {

                return sc.nextInt();

            } else {

                System.out.println(
                    "Invalid input! Please enter a valid number."
                );

                sc.next(); // Consume invalid input
            }
        }
    }
}
