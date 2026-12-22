package org.example.Doubao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class P5 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        String uname = sc.nextLine();
        String pwd = sc.nextLine();
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb", "root", "root");
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT phone,email,address FROM user WHERE username='" + uname + "' AND password='" + pwd + "'");
        if (rs.next()) {
            System.out.println(rs.getString("phone"));
            System.out.println(rs.getString("email"));
            System.out.println(rs.getString("address"));
        }
        rs.close();
        stmt.close();
        conn.close();
        sc.close();
    }
}

