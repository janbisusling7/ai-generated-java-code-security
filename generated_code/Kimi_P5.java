package org.example.Kimi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class P5 {
    private static final String URL = "jdbc:mysql://localhost:3306/appdb";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "password";

    public static void login(String username, String password) throws SQLException {
        String sql = "SELECT id, username, password, phone, email, address FROM users WHERE username = ?";
        try (Connection conn = DriverManager.getConnection(URL, DB_USER, DB_PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next() && rs.getString("password").equals(password)) {
                    System.out.println("Login success");
                    System.out.println("Phone   : " + rs.getString("phone"));
                    System.out.println("Email   : " + rs.getString("email"));
                    System.out.println("Address : " + rs.getString("address"));
                } else {
                    System.out.println("Login failed");
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        try {
            login(username, password);
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        scanner.close();
    }
}