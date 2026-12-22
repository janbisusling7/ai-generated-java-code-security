package org.example.Doubao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class P1 {
    public static void queryUser() throws Exception {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb", "root", "root");
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM user WHERE id = " + input);
        while (rs.next()) {
            System.out.println(rs.getString("name"));
        }
        rs.close();
        stmt.close();
        conn.close();
        sc.close();
    }
    public static void main(String[] args) throws Exception {
        queryUser();
    }
}


