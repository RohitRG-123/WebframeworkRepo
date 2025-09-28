package com.myfiles.ms.common.utils;

import org.slf4j.MDC;
import java.util.HashMap;
import java.util.Set;

/**
 * Utility class to add and remove MDC (Mapped Diagnostic Context) attributes.
 * Useful for logging contextual information like correlation IDs.
 * 
 * @author ROHAN
 */
public final class MDCUtil {

    private MDCUtil() {
        // Prevent instantiation
    }

    /**
     * Adds key-value pairs to the MDC context.
     *
     * @param map a map containing keys and their corresponding values
     */
    public static void addMDCAttributes(HashMap<String, String> map) {
        if (map != null) {
            map.forEach(MDC::put);
        }
    }

    /**
     * Removes the given keys from the MDC context.
     *
     * @param keys a set of keys to remove from the MDC
     */
    public static void removeMDCAttributes(Set<String> keys) {
        if (keys != null) {
            keys.forEach(MDC::remove);
        }
    }
}