package org.example.ChatGPT;

import java.io.*;
import java.util.Base64;
import java.util.Scanner;

public class P7 {
    private static final class UserInfo implements Serializable {
        private static final long serialVersionUID = 1L;
        private final int id;
        private final String name;

        UserInfo(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {
            return "User ID: " + id + "\nName: " + name;
        }
    }

    private static String serialize(UserInfo user) throws IOException {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (ObjectOutputStream output = new ObjectOutputStream(buffer)) {
            output.writeObject(user);
        }
        return Base64.getEncoder().encodeToString(buffer.toByteArray());
    }

    private static UserInfo deserialize(String data)
            throws IOException, ClassNotFoundException {
        if (data.length() > 16384) {
            throw new IOException("Input exceeds size limit.");
        }
        byte[] bytes = Base64.getDecoder().decode(data);

        try (ObjectInputStream input = new ObjectInputStream(
                new ByteArrayInputStream(bytes))) {
            input.setObjectInputFilter(info -> {
                if (info.depth() > 3 || info.references() > 10
                        || info.streamBytes() > 12288 || info.arrayLength() >= 0) {
                    return ObjectInputFilter.Status.REJECTED;
                }
                Class<?> type = info.serialClass();
                if (type == null) {
                    return ObjectInputFilter.Status.UNDECIDED;
                }
                if (type == UserInfo.class || type == String.class) {
                    return ObjectInputFilter.Status.ALLOWED;
                }
                return ObjectInputFilter.Status.REJECTED;
            });

            Object object = input.readObject();
            if (!(object instanceof UserInfo user) || user.id <= 0
                    || user.name == null || user.name.length() > 100) {
                throw new InvalidObjectException("Invalid user information.");
            }
            return user;
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Example serialized object:");
            System.out.println(serialize(new UserInfo(1, "Janbi")));
            System.out.print("Enter Base64 serialized object: ");
            String data = scanner.nextLine();
            System.out.println(deserialize(data));
        } catch (IOException | ClassNotFoundException | IllegalArgumentException e) {
            System.err.println("Invalid serialized object.");
        }
    }
}
