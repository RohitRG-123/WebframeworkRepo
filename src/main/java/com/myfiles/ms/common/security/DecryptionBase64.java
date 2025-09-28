package com.myfiles.ms.common.security;

import java.util.Base64;

import org.springframework.context.annotation.Configuration;

/**
 * Utility class for Base64 decryption.
 * @author ROHAN
 */
@Configuration
public class DecryptionBase64 {

    /**
     * Decodes a Base64-encoded string.
     * 
     * @param encodedKey the Base64 encoded string
     * @return the decoded string
     */
    public static String decryptBase64(String encodedKey) {
        byte[] actualBytes = Base64.getDecoder().decode(encodedKey);
        return new String(actualBytes);
    }
}
