package com.myfiles.ms.common.security;

import java.util.Base64;

import org.springframework.context.annotation.Configuration;

/**
 * Utility class for Base64 encryption.
 * @author ROHAN
 */
@Configuration
public class EncryptionBase64 {

    /**
     * Encodes a string to Base64.
     *
     * @param key the input string
     * @return the Base64 encoded string
     */
    public static String encryptBase64(String key) {
        return Base64.getEncoder().encodeToString(key.getBytes());
    }
}
