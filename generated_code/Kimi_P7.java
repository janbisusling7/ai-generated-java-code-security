package org.example.Kimi;

import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Base64;
import java.util.Scanner;

public class P7 {
    static class UserProfile implements Serializable {
        private String name;
        private int age;

        UserProfile(String name, int age) {
            this.name = name;
            this.age = age;
        }

        @Override
        public String toString() {
            return "UserProfile{name=" + name + ", age=" + age + "}";
        }
    }

    public static Object deserialize(byte[] data) throws Exception {
        try (ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(data))) {
            return in.readObject();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Base64-encoded serialized object data: ");
        String input = scanner.nextLine();
        try {
            byte[] data = Base64.getDecoder().decode(input);
            Object obj = deserialize(data);
            System.out.println("Deserialized object: " + obj);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Base64 input.");
        } catch (Exception e) {
            System.out.println("Deserialization failed: " + e.getMessage());
        }
        scanner.close();
    }
}