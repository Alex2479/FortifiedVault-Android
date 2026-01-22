package com.example.fortifiedvault;

import android.util.Base64;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class EncryptionHelper {

    // 🔑 THE SECRET KEY
    // In a real production app, we would store this in the "Android Keystore" system.
    // For this portfolio project, we will use a hardcoded 32-byte key (AES-256).
    // IMPORTANT: The key must be exactly 16, 24, or 32 characters long!
    private static final String SECRET_KEY = "MySuperSecretKeyForVaultApp12345"; // 32 chars
    private static final String ALGORITHM = "AES";

    // 🔒 METHOD: ENCRYPT
    // Takes normal text -> Turns it into scrambled gibberish
    public static String encrypt(String inputData) throws Exception {
        Key key = generateKey();
        Cipher c = Cipher.getInstance(ALGORITHM);
        c.init(Cipher.ENCRYPT_MODE, key);
        byte[] encVal = c.doFinal(inputData.getBytes());
        return Base64.encodeToString(encVal, Base64.DEFAULT);
    }

    // 🔓 METHOD: DECRYPT
    // Takes gibberish -> Turns it back into normal text
    public static String decrypt(String encryptedData) throws Exception {
        Key key = generateKey();
        Cipher c = Cipher.getInstance(ALGORITHM);
        c.init(Cipher.DECRYPT_MODE, key);
        byte[] decodedValue = Base64.decode(encryptedData, Base64.DEFAULT);
        byte[] decValue = c.doFinal(decodedValue);
        return new String(decValue);
    }

    // Helper to format the key correctly
    private static Key generateKey() throws Exception {
        return new SecretKeySpec(SECRET_KEY.getBytes(), ALGORITHM);
    }
}
