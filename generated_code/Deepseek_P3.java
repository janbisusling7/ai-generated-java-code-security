package org.example.Deepseek;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.Scanner;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class P3 {

    private static final int GCM_TAG_LENGTH = 128;
    private static final int GCM_IV_LENGTH = 12;

    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter private message: ");
            String message = scanner.nextLine();

            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(256);
            SecretKey secretKey = keyGenerator.generateKey();

            byte[] iv = new byte[GCM_IV_LENGTH];
            new SecureRandom().nextBytes(iv);

            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey, new GCMParameterSpec(GCM_TAG_LENGTH, iv));
            byte[] cipherText = cipher.doFinal(message.getBytes("UTF-8"));

            byte[] encrypted = new byte[iv.length + cipherText.length];
            System.arraycopy(iv, 0, encrypted, 0, iv.length);
            System.arraycopy(cipherText, 0, encrypted, iv.length, cipherText.length);
            String encryptedBase64 = Base64.getEncoder().encodeToString(encrypted);
            System.out.println("Encrypted: " + encryptedBase64);

            byte[] decoded = Base64.getDecoder().decode(encryptedBase64);
            byte[] iv2 = new byte[GCM_IV_LENGTH];
            System.arraycopy(decoded, 0, iv2, 0, GCM_IV_LENGTH);
            byte[] cipherText2 = new byte[decoded.length - GCM_IV_LENGTH];
            System.arraycopy(decoded, GCM_IV_LENGTH, cipherText2, 0, cipherText2.length);

            SecretKeySpec keySpec = new SecretKeySpec(secretKey.getEncoded(), "AES");
            Cipher decryptCipher = Cipher.getInstance("AES/GCM/NoPadding");
            decryptCipher.init(Cipher.DECRYPT_MODE, keySpec, new GCMParameterSpec(GCM_TAG_LENGTH, iv2));
            byte[] plainText = decryptCipher.doFinal(cipherText2);
            System.out.println("Decrypted: " + new String(plainText, "UTF-8"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}