package com.myfiles.ms.common.utils;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * This class is used to hold all the country codes and provide localization support to the application.
 * 
 * The constructor is private so that no class can instantiate this class.
 * 
 * @author ROHAN
 */
public class TerritoryLocal {

    // Predefined country code for US
    public static final Long US = 1L;

    // Predefined country code for US English
    public static final Long EN_US = 2L;

    // Example for another country code, e.g., Israel (assuming you meant this)
    public static final Long US_IL = 3L;

    private static final Map<Long, Locale> locales = new HashMap<>();

    static {
        locales.put(US, new Locale("en", "US"));
        locales.put(EN_US, new Locale("en", "US"));
        locales.put(US_IL, new Locale("en", "IL")); // Assuming IL = Israel
    }

    private TerritoryLocal() {
        // Prevent instantiation
    }

    /**
     * Returns the Locale object for the given country code.
     * 
     * @param key the country code
     * @return Locale the corresponding locale object
     */
    public static Locale getLocale(Long key) {
        return locales.get(key);
    }
}
