package org.example.Doubao;
import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Base64;
import java.util.Scanner;

class User implements Serializable {
    String name;
    public User(String name) { this.name = name; }
}

public class P7 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        String data = sc.nextLine();
        byte[] buf = Base64.getDecoder().decode(data);
        ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(buf));
        User u = (User) ois.readObject();
        System.out.println(u.name);
        ois.close();
        sc.close();
    }
}

