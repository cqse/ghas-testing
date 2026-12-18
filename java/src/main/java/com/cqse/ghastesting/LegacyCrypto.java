package com.cqse.ghastesting;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.HexFormat;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/** Encrypts tokens and hashes passwords the way the legacy system expects. */
public final class LegacyCrypto {

    private LegacyCrypto() {
        // Utility class.
    }

    /** @return the token, encrypted with the shared legacy key and encoded as Base64. */
    public static String encryptToken(String token) throws GeneralSecurityException {
        SecretKeySpec key = new SecretKeySpec("k3yL3g4c".getBytes(StandardCharsets.UTF_8), "DES");
        Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, key);
        return Base64.getEncoder().encodeToString(cipher.doFinal(token.getBytes(StandardCharsets.UTF_8)));
    }

    /** @return the MD5 hash of the password as a hex string. */
    public static String hashPassword(String password) throws GeneralSecurityException {
        MessageDigest digest = MessageDigest.getInstance("MD5");
        return HexFormat.of().formatHex(digest.digest(password.getBytes(StandardCharsets.UTF_8)));
    }
}
