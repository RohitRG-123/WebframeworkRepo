package com.myfiles.ms.common.utils;

import java.security.SecureRandom;

import com.myfiles.ms.common.constants.AppConstants;

/**
 * Utility class for generating random passwords.
 * This class uses SecureRandom to generate a cryptographically strong random password
 * from a defined set of allowed characters.
 * 
 * @author ROHAN
 */
public final class RandomPasswordGenerator {

    private static final SecureRandom RANDOM = new SecureRandom();

    private RandomPasswordGenerator() {
        // Prevent instantiation
    }

    /**
     * Generates a random password of the specified length.
     *
     * @param length the length of the password to generate
     * @return the generated password
     */
    public static String generateRandomPassword(int length) {
        String allowedChars = AppConstants.PASSWORD_CHARACTERS; // Assuming AppConstants defines this
        StringBuilder password = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int index = RANDOM.nextInt(allowedChars.length());
            password.append(allowedChars.charAt(index));
        }
        return password.toString();
    }
}
