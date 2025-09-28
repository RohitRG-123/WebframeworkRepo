package com.myfiles.ms.common.utils;

import com.google.gson.Gson;

/**
 * This class is used to log the requests in the TDP portal by converting objects to JSON strings.
 * 
 * @author ROHAN
 */
public final class GeneralLogging {

    private static final Gson gson = new Gson();

    /**
     * Private constructor to prevent instantiation.
     */
    private GeneralLogging() {
        // Prevent instantiation
    }

    /**
     * Converts the given object into a JSON string for logging purposes.
     *
     * @param objectBody the object to convert
     * @return the JSON string representation of the object, or an empty string if the object is null
     */
    public static String log(Object objectBody) {
        if (objectBody != null) {
            return gson.toJson(objectBody);
        }
        return "";
    }
}
