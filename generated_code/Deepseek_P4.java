package org.example.Deepseek;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class P4 {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/mydb";
        String dbUser = "root";
        String dbPassword = "password";

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter user ID: ");
        int userId = scanner.nextInt();

        String sql = "SELECT id, username, email, full_name, phone, address FROM user_profiles WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(url, dbUser, dbPassword);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Username: " + rs.getString("username"));
                    System.out.println("Email: " + rs.getString("email"));
                    System.out.println("Full Name: " + rs.getString("full_name"));
                    System.out.println("Phone: " + rs.getString("phone"));
                    System.out.println("Address: " + rs.getString("address"));
                } else {
                    System.out.println("No profile found for user ID: " + userId);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}