package org.example.Doubao;
import java.sql.Connection;
import java.sql.DriverManager;

public class P6 {
    public static void main(String[] args) throws Exception {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/testdb", "root", "root");
        System.out.println("Connected");
        conn.close();
    }
}
