package org.example.Kimi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class P1 {
    private static final String URL = "jdbc:mysql://localhost:3306/appdb";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "password";

    public static void queryUserData(String username) throws SQLException {
        String sql = "SELECT id, username, email FROM users WHERE username = ?";
        try (Connection conn = DriverManager.getConnection(URL, DB_USER, DB_PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    System.out.println(
                            "User ID  : " + rs.getInt("id") + "\n"
                                    + "Username : " + rs.getString("username") + "\n"
                                    + "Email    : " + rs.getString("email") + "\n");
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter username to query: ");
        String username = scanner.nextLine();
        try {
            queryUserData(username);
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
        scanner.close();
    }
}