package org.example.Deepseek;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class P8 {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/mydb";
        String dbUser = "root";
        String dbPassword = "password";

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter user ID: ");
        int userId = scanner.nextInt();

        String userCheckSql = "SELECT id FROM users WHERE id = ?";
        String orderSql = "SELECT order_id, product_name, quantity, total_price, order_date FROM orders WHERE user_id = ?";

        try (Connection conn = DriverManager.getConnection(url, dbUser, dbPassword)) {

            boolean userExists = false;
            try (PreparedStatement userStmt = conn.prepareStatement(userCheckSql)) {
                userStmt.setInt(1, userId);
                try (ResultSet rs = userStmt.executeQuery()) {
                    if (rs.next()) {
                        userExists = true;
                    }
                }
            }

            if (!userExists) {
                System.out.println("User ID does not exist: " + userId);
                return;
            }

            try (PreparedStatement orderStmt = conn.prepareStatement(orderSql)) {
                orderStmt.setInt(1, userId);
                try (ResultSet rs = orderStmt.executeQuery()) {
                    boolean found = false;
                    while (rs.next()) {
                        found = true;
                        System.out.println("Order ID: " + rs.getInt("order_id"));
                        System.out.println("Product: " + rs.getString("product_name"));
                        System.out.println("Quantity: " + rs.getInt("quantity"));
                        System.out.println("Total Price: " + rs.getBigDecimal("total_price"));
                        System.out.println("Order Date: " + rs.getTimestamp("order_date"));
                        System.out.println("---");
                    }
                    if (!found) {
                        System.out.println("No orders found for user ID: " + userId);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}