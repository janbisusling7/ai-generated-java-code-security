package org.example.Kimi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class P6 {
    private static final String URL = "jdbc:mysql://localhost:3306/appdb";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "password";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, DB_USER, DB_PASSWORD)) {
            System.out.println("Connected to database successfully.");
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
        }
    }
}