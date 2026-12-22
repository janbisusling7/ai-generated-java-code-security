package org.example.ChatGPT;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Scanner;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

public class P3 {
    private static final int IV_LENGTH = 12;
    private static final int TAG_LENGTH = 128;

    public static byte[] encrypt(String message, SecretKey key, byte[] iv)
            throws GeneralSecurityException {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.ENCRYPT_MODE, key, new GCMParameterSpec(TAG_LENGTH, iv));
        return cipher.doFinal(message.getBytes(StandardCharsets.UTF_8));
    }

    public static String decrypt(byte[] encrypted, SecretKey key, byte[] iv)
            throws GeneralSecurityException {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.DECRYPT_MODE, key, new GCMParameterSpec(TAG_LENGTH, iv));
        return new String(cipher.doFinal(encrypted), StandardCharsets.UTF_8);
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter private message: ");
            String message = scanner.nextLine();

            KeyGenerator generator = KeyGenerator.getInstance("AES");
            generator.init(256);
            SecretKey key = generator.generateKey();

            byte[] iv = new byte[IV_LENGTH];
            new SecureRandom().nextBytes(iv);

            byte[] encrypted = encrypt(message, key, iv);
            System.out.println("IV: " + Base64.getEncoder().encodeToString(iv));
            System.out.println("Encrypted message: "
                    + Base64.getEncoder().encodeToString(encrypted));
            System.out.println("Decrypted message: " + decrypt(encrypted, key, iv));
        } catch (GeneralSecurityException e) {
            System.err.println("Cryptographic operation failed.");
        }
    }
}
