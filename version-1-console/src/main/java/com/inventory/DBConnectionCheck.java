
package com.inventory;

import com.inventory.util.DBConnection;
import com.mysql.cj.jdbc.AbandonedConnectionCleanupThread;

import java.sql.Connection;
import java.sql.SQLException;

public class DBConnectionCheck {

    public static void main(String[] args) {

        try (Connection connection = DBConnection.getConnection()) {

            System.out.println("Database connection successful!");

            System.out.println(
                "Connected database: " + connection.getCatalog()
            );

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            System.out.println("Error: " + e.getMessage());

        } finally {

            try {
                AbandonedConnectionCleanupThread.checkedShutdown();

                System.out.println("MySQL cleanup thread stopped.");

            } catch (Exception e) {

                System.out.println(
                    "Cleanup warning: " + e.getMessage()
                );
            }
        }
    }
}
