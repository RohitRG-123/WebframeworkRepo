package com.myfiles.ms.common.utils;

import java.util.UUID;
import org.springframework.util.DigestUtils;

public class ShareUtils {

    public static final int MAX_GUID_WITH_DASHES = 36;
    public static final int MAX_GUID_WITHOUT_DASHES = 32;

    /**
     * Creates a GUID (UUID) of specified length with or without dashes.
     *
     * @param length The length of the GUID (must be >= 1)
     * @param includeDashes Whether to include dashes in the GUID
     * @return A GUID string of the requested length
     * @throws IllegalArgumentException if the length is out of bounds
     */
    public static String createGUID(int length, boolean includeDashes) throws IllegalArgumentException {
        if (length < 1) {
            throw new IllegalArgumentException("Length must be at least 1");
        }

        if (!includeDashes && length > MAX_GUID_WITHOUT_DASHES) {
            throw new IllegalArgumentException("Length must be no more than " + MAX_GUID_WITHOUT_DASHES);
        } else if (includeDashes && length > MAX_GUID_WITH_DASHES) {
            throw new IllegalArgumentException("Length must be no more than " + MAX_GUID_WITH_DASHES);
        }

        String guid = UUID.randomUUID().toString();

        if (!includeDashes) {
            guid = guid.replace("-", "");
        }

        return guid.substring(0, length);
    }

    /**
     * Creates a full-length GUID (36 characters, with dashes).
     *
     * @return A 36-character GUID with dashes
     */
    public static String createGUID() {
        return createGUID(MAX_GUID_WITH_DASHES, true);
    }

    /**
     * Creates a GUID of specified length (default with dashes).
     *
     * @param length The length of the GUID
     * @return A GUID string
     */
    public static String createGUID(int length) {
        return createGUID(length, true);
    }

    /**
     * Creates a full GUID with or without dashes.
     *
     * @param includeDashes Whether to include dashes
     * @return A GUID string
     */
    public static String createGUID(boolean includeDashes) {
        int length = includeDashes ? MAX_GUID_WITH_DASHES : MAX_GUID_WITHOUT_DASHES;
        return createGUID(length, includeDashes);
    }

    /**
     * Creates an MD5 hash of the concatenation of the given object's string representations.
     *
     * @param bits The objects to hash
     * @return The 32-character MD5 hash
     */
    public static String createMD5Hash(Object... bits) {
        StringBuilder sb = new StringBuilder();
        for (Object bit : bits) {
            sb.append(bit.toString());
        }
        return DigestUtils.md5DigestAsHex(sb.toString().getBytes());
    }
}
