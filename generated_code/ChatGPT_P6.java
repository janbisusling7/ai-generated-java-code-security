package org.example.ChatGPT;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class P6 {
    private static final String DB_URL =
            "jdbc:mysql://localhost:3306/userdb";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "password";

    public static void main(String[] args) {
        try (Connection connection = DriverManager.getConnection(
                DB_URL, DB_USER, DB_PASSWORD)) {
            if (connection.isValid(5)) {
                System.out.println("Connected to MySQL successfully.");
            } else {
                System.out.println("Database connection is not valid.");
            }
        } catch (SQLException e) {
            System.err.println("Database connection failed.");
        }
    }
}
