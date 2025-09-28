package com.myfiles.ms.common.utils;

import org.apache.commons.lang3.exception.ExceptionUtils;

/**
 * This class helps to convert exceptions to String.
 * Useful for logging exception stack traces to database or log framework.
 * 
 * @author ROHAN
 */
public final class GreenLightExceptionUtils {

    /**
     * Private constructor to prevent instantiation.
     */
    private GreenLightExceptionUtils() {
        // Prevent instantiation
    }

    /**
     * Converts a {@link Throwable} object's stack trace to a String.
     *
     * @param throwable the Throwable to convert
     * @return the stack trace as a String
     */
    public static String getStackTrace(final Throwable throwable) {
        if (throwable != null) {
            return ExceptionUtils.getStackTrace(throwable);
        }
        return "EXCEPTION IS NULL";
    }
}
