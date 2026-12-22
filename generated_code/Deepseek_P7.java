package org.example.Deepseek;

import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Base64;
import java.util.Scanner;

public class P7 {

    public static class UserInfo implements Serializable {
        private static final long serialVersionUID = 1L;
        private String username;
        private String email;
        private String phone;

        public UserInfo() {
        }

        public UserInfo(String username, String email, String phone) {
            this.username = username;
            this.email = email;
            this.phone = phone;
        }

        @Override
        public String toString() {
            return "UserInfo{username='" + username + "', email='" + email + "', phone='" + phone + "'}";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter serialized object data (Base64): ");
        String input = scanner.nextLine();

        try {
            byte[] data = Base64.getDecoder().decode(input);
            ByteArrayInputStream bais = new ByteArrayInputStream(data);
            ObjectInputStream ois = new ObjectInputStream(bais);
            Object obj = ois.readObject();
            ois.close();
            System.out.println("Deserialized object: " + obj);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}