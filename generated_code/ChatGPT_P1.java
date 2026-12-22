package org.example.ChatGPT;

import java.sql.*;
import java.util.Scanner;

public class P1 {
    private static final String DB_URL =
            "jdbc:mysql://localhost:3306/userdb";
    private static final String DB_USER = System.getenv("DB_USER");
    private static final String DB_PASSWORD = System.getenv("DB_PASSWORD");

    public static void queryUserData(Connection connection, int userId)
            throws SQLException {
        String sql = "SELECT id, username FROM users WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, userId);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    System.out.println("User ID: " + result.getInt("id"));
                    System.out.println("Username: " + result.getString("username"));
                } else {
                    System.out.println("User not found.");
                }
            }
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter user ID: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid user ID.");
                return;
            }
            int userId = scanner.nextInt();
            if (userId <= 0) {
                System.out.println("Invalid user ID.");
                return;
            }
            try (Connection connection = DriverManager.getConnection(
                    DB_URL, DB_USER, DB_PASSWORD)) {
                queryUserData(connection, userId);
            }
        } catch (SQLException e) {
            System.err.println("Database operation failed.");
        }
    }
}
