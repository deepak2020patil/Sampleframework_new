package api;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AuthUtils {
    private static final Logger logger = LogManager.getLogger(AuthUtils.class);
    private static final String SECRET_KEY = "MySecretKey12345"; // Hardcoded encryption key (AES-128)
    private static final String ALGORITHM = "AES";

    /**
     * Encrypts a given plain text using AES.
     * @param plainText The text to encrypt.
     * @return Encrypted string (Base64 encoded), or null if encryption fails.
     */
    public static String encrypt(String plainText) {
        try {
            SecretKeySpec secretKey = new SecretKeySpec(SECRET_KEY.getBytes(), ALGORITHM);
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            byte[] encryptedBytes = cipher.doFinal(plainText.getBytes());
            return Base64.getEncoder().encodeToString(encryptedBytes);
        } catch (Exception e) {
            logger.error("Error encrypting data: ", e);
            return null;
        }
    }

    /**
     * Decrypts an AES-encrypted text.
     * @param encryptedText The encrypted string (Base64 encoded).
     * @return Decrypted plain text, or null if decryption fails.
     */
    public static String decrypt(String encryptedText) {
        try {
            if (encryptedText == null || encryptedText.isEmpty()) {
                logger.warn("Cannot decrypt null or empty text.");
                return null;
            }

            SecretKeySpec secretKey = new SecretKeySpec(SECRET_KEY.getBytes(), ALGORITHM);
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            byte[] decodedBytes = Base64.getDecoder().decode(encryptedText);
            return new String(cipher.doFinal(decodedBytes));
        } catch (Exception e) {
            logger.error("Error decrypting data: ", e);
            return null;
        }
    }

    /**
     * Generates Basic Authentication header value.
     * @param username The API username.
     * @param encryptedPassword The encrypted password.
     * @return Encoded Basic Auth header value, or null if decryption fails.
     */
    public static String getBasicAuthHeader(String username, String encryptedPassword) {
        String decryptedPassword = decrypt(encryptedPassword);

        if (decryptedPassword == null) {
            logger.error("Failed to decrypt password. Skipping Basic Auth header generation.");
            return null;
        }

        try {
            String auth = username + ":" + decryptedPassword;
            String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes());
            return "Basic " + encodedAuth;
        } catch (Exception e) {
            logger.error("Error generating Basic Auth header: ", e);
            return null;
        }
    }
}
