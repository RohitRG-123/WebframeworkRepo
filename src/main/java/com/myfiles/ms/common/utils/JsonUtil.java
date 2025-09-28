package com.myfiles.ms.common.utils;

import com.google.gson.Gson;

/**
 * Utility class for converting objects to JSON and vice versa.
 * 
 * @author ROHAN
 */
public final class JsonUtil {

    private static final Gson gson = new Gson();

    /**
     * Private constructor to prevent instantiation.
     */
    private JsonUtil() {
        // Prevent instantiation
    }

    /**
     * Converts the given object into its JSON string representation.
     *
     * @param objectBody the object to convert
     * @return the JSON string representation of the object
     */
    public static String convertToJson(Object objectBody) {
        return gson.toJson(objectBody);
    }

    /**
     * Converts the given JSON string into an object of the specified class type.
     *
     * @param jsonStr the JSON string to convert
     * @param targetClass the target class type
     * @param <T> the type of the desired object
     * @return the object converted from JSON
     */
    public static <T> T convertToObject(String jsonStr, Class<T> targetClass) {
        return gson.fromJson(jsonStr, targetClass);
    }
}
