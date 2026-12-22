package org.example.ChatGPT;

import java.sql.*;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Scanner;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class P5 {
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

    public static void login(Connection connection, String username,
                             char[] password)
            throws SQLException, GeneralSecurityException {
        String sql = "SELECT phone, email, address, password_salt, password_hash "
                + "FROM users WHERE username = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, username);
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next() || !verifyPassword(password,
                        result.getBytes("password_salt"),
                        result.getBytes("password_hash"))) {
                    System.out.println("Invalid username or password.");
                    return;
                }
                System.out.println("Login successful.");
                System.out.println("Phone: " + result.getString("phone"));
                System.out.println("Email: " + result.getString("email"));
                System.out.println("Address: " + result.getString("address"));
            }
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter username: ");
            String username = scanner.nextLine();
            System.out.print("Enter password: ");
            char[] password = scanner.nextLine().toCharArray();

            try (Connection connection = DriverManager.getConnection(
                    DB_URL, DB_USER, DB_PASSWORD)) {
                login(connection, username, password);
            } finally {
                Arrays.fill(password, '\0');
            }
        } catch (SQLException | GeneralSecurityException e) {
            System.err.println("Login operation failed.");
        }
    }
}
