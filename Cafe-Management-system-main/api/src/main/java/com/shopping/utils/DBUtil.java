package com.shopping.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Central JDBC connection factory.
 *
 * Configure DB_URL, DB_USERNAME and DB_PASSWORD in the runtime environment.
 * Never commit database credentials to source control.
 */
public final class DBUtil {

    private DBUtil() {
        // Utility class
    }

    public static Connection getConnection() throws ClassNotFoundException {
        String url = requiredEnvironmentVariable("DB_URL");
        String user = requiredEnvironmentVariable("DB_USERNAME");
        String password = requiredEnvironmentVariable("DB_PASSWORD");

        Class.forName("com.mysql.cj.jdbc.Driver");
        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException exception) {
            throw new IllegalStateException("Unable to connect to the configured database.", exception);
        }
    }

    private static String requiredEnvironmentVariable(String name) {
        String value = System.getenv(name);
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalStateException(
                "Missing required environment variable: " + name
            );
        }
        return value;
    }
}
