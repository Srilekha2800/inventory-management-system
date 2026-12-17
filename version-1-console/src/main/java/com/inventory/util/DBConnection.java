
package com.inventory.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = System.getenv("DB_URL");
    private static final String USERNAME = System.getenv("DB_USERNAME");
    private static final String PASSWORD = System.getenv("DB_PASSWORD");

    public static Connection getConnection() throws SQLException {
        requireEnvironmentVariable("DB_URL", URL);
        requireEnvironmentVariable("DB_USERNAME", USERNAME);
        requireEnvironmentVariable("DB_PASSWORD", PASSWORD);

        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    private static void requireEnvironmentVariable(String name, String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Required environment variable " + name + " is missing or empty.");
        }
    }
}
