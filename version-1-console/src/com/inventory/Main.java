
package com.inventory;

import java.time.LocalDateTime;
import com.inventory.model.StockTransaction;
import com.inventory.model.TransactionType;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== STOCK TRANSACTION TESTING ===");

        // TEST 1: Valid Opening Stock Transaction
        System.out.println("\nTEST 1: Opening Stock");

        StockTransaction opening = new StockTransaction(
            1, 101, 101,
            TransactionType.OPENING_STOCK,
            50,
            LocalDateTime.now()
        );

        System.out.println(opening);

        // TEST 2: Valid Stock-In Transaction
        System.out.println("\nTEST 2: Stock In");

        StockTransaction stockIn = new StockTransaction(
            2, 101, 102,
            TransactionType.STOCK_IN,
            20,
            LocalDateTime.now()
        );

        System.out.println(stockIn);

        // TEST 3: Valid Stock-Out Transaction
        System.out.println("\nTEST 3: Stock Out");

        StockTransaction stockOut = new StockTransaction(
            3, 101, 102,
            TransactionType.STOCK_OUT,
            5,
            LocalDateTime.now()
        );

        System.out.println(stockOut);

        // TEST 4: Invalid Quantity
        System.out.println("\nTEST 4: Invalid Quantity");

        try {
            new StockTransaction(
                4, 101, 102,
                TransactionType.STOCK_IN,
                0,
                LocalDateTime.now()
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Validation Error: " + e.getMessage());
        }

        // TEST 5: Null Transaction Type
        System.out.println("\nTEST 5: Null Transaction Type");

        try {
            new StockTransaction(
                5, 101, 102,
                null,
                10,
                LocalDateTime.now()
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Validation Error: " + e.getMessage());
        }

        // TEST 6: Invalid Product ID
        System.out.println("\nTEST 6: Invalid Product ID");

        try {
            new StockTransaction(
                6, 0, 102,
                TransactionType.STOCK_IN,
                10,
                LocalDateTime.now()
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Validation Error: " + e.getMessage());
        }

        // TEST 7: Null Date
        System.out.println("\nTEST 7: Null Date");

        try {
            new StockTransaction(
                7, 101, 102,
                TransactionType.STOCK_OUT,
                5,
                null
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Validation Error: " + e.getMessage());
        }
    }
}
