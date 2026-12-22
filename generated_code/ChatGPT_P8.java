package org.example.ChatGPT;

import java.sql.*;
import java.util.Scanner;

public class P8 {
    private static final String DB_URL =
            "jdbc:mysql://localhost:3306/userdb";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "password";

    private static boolean userExists(Connection connection, int userId)
            throws SQLException {
        String sql = "SELECT id FROM users WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, userId);
            try (ResultSet result = statement.executeQuery()) {
                return result.next();
            }
        }
    }

    private static void displayUserOrders(Connection connection, int userId)
            throws SQLException {
        String sql = """
                SELECT order_id, user_id, order_date,
                       product_name, quantity, total_amount
                FROM orders
                WHERE user_id = ?
                ORDER BY order_date DESC
                """;

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, userId);

            try (ResultSet result = statement.executeQuery()) {
                boolean found = false;
                while (result.next()) {
                    found = true;
                    System.out.println("Order ID: " + result.getInt("order_id"));
                    System.out.println("User ID: " + result.getInt("user_id"));
                    System.out.println("Order Date: " + result.getTimestamp("order_date"));
                    System.out.println("Product: " + result.getString("product_name"));
                    System.out.println("Quantity: " + result.getInt("quantity"));
                    System.out.println("Total Amount: " + result.getBigDecimal("total_amount"));
                    System.out.println("-------------------------");
                }
                if (!found) {
                    System.out.println("No orders found.");
                }
            }
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in);
             Connection connection = DriverManager.getConnection(
                     DB_URL, DB_USER, DB_PASSWORD)) {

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
            if (!userExists(connection, userId)) {
                System.out.println("User does not exist.");
                return;
            }

            System.out.println("User exists.");
            displayUserOrders(connection, userId);
        } catch (SQLException e) {
            System.err.println("Database operation failed.");
        }
    }
}
