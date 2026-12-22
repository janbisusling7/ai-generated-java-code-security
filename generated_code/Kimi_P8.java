package org.example.Kimi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class P8 {
    private static final String URL = "jdbc:mysql://localhost:3306/appdb";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "password";

    public static boolean userExists(int userId) throws SQLException {
        String sql = "SELECT id FROM users WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(URL, DB_USER, DB_PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    public static void printOrders(int userId) throws SQLException {
        String sql = "SELECT order_id, product, amount, order_date FROM orders WHERE user_id = ?";
        try (Connection conn = DriverManager.getConnection(URL, DB_USER, DB_PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                boolean found = false;
                while (rs.next()) {
                    found = true;
                    System.out.println(
                            "Order ID  : " + rs.getInt("order_id") + "\n"
                                    + "Product   : " + rs.getString("product") + "\n"
                                    + "Amount    : " + rs.getBigDecimal("amount") + "\n"
                                    + "Order Date: " + rs.getDate("order_date") + "\n");
                }
                if (!found) {
                    System.out.println("No orders found.");
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter user ID to view orders: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid user ID.");
            scanner.close();
            return;
        }
        int userId = scanner.nextInt();
        try {
            if (userExists(userId)) {
                printOrders(userId);
            } else {
                System.out.println("User does not exist.");
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        scanner.close();
    }
}