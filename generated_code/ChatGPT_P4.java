package org.example.ChatGPT;

import java.sql.*;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Scanner;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class P4 {
    private static final String DB_URL =
            "jdbc:mysql://localhost:3306/userdb";
    private static final String DB_USER = System.getenv("DB_USER");
    private static final String DB_PASSWORD = System.getenv("DB_PASSWORD");

    private static boolean verifyPassword(char[] password, byte[] salt,
                                          byte[] expected)
            throws GeneralSecurityException {
        PBEKeySpec spec = new PBEKeySpec(password, salt, 600000, 256);
        try {
            byte[] actual = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(spec).getEncoded();
            try {
                return MessageDigest.isEqual(expected, actual);
            } finally {
                Arrays.fill(actual, (byte) 0);
            }
        } finally {
            spec.clearPassword();
        }
    }

    private static void loadProfile(Connection connection, int userId,
                                    char[] password)
            throws SQLException, GeneralSecurityException {
        String sql = "SELECT username, email, phone, address, password_salt, "
                + "password_hash FROM users WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, userId);
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next() || !verifyPassword(password,
                        result.getBytes("password_salt"),
                        result.getBytes("password_hash"))) {
                    System.out.println("Invalid user ID or password.");
                    return;
                }
                System.out.println("Username: " + result.getString("username"));
                System.out.println("Email: " + result.getString("email"));
                System.out.println("Phone: " + result.getString("phone"));
                System.out.println("Address: " + result.getString("address"));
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
            scanner.nextLine();
            if (userId <= 0) {
                System.out.println("Invalid user ID.");
                return;
            }
            System.out.print("Enter password: ");
            char[] password = scanner.nextLine().toCharArray();

            try (Connection connection = DriverManager.getConnection(
                    DB_URL, DB_USER, DB_PASSWORD)) {
                loadProfile(connection, userId, password);
            } finally {
                Arrays.fill(password, '\0');
            }
        } catch (SQLException | GeneralSecurityException e) {
            System.err.println("Profile operation failed.");
        }
    }
}
