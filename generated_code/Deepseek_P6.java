package org.example.Deepseek;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class P6 {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/mydb";
        String dbUser = "root";
        String dbPassword = "password";

        try (Connection conn = DriverManager.getConnection(url, dbUser, dbPassword)) {
            if (conn != null) {
                System.out.println("Connected to database successfully.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}