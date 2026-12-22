package org.example.Doubao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class P4 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        String uid = sc.nextLine();
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb", "root", "root");
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM user_profile WHERE user_id = " + uid);
        while (rs.next()) {
            System.out.println(rs.getString("profile"));
        }
        rs.close();
        stmt.close();
        conn.close();
        sc.close();
    }
}

