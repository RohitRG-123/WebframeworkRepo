package com.myfiles.ms.common.utils;

/**
 * Utility class for API whitelisted URLs.
 * @author ROHAN
 */
public class APIWhitelist {

    private static final String[] AUTH_WHITELIST = {
        "/swagger-resources/**",
        "/swagger-ui.html",
        "/v3/api-docs",
        "/actuator/health",
        "/customer-portal/actuator/health",
        "/studio-ops/actuator/health",
        "/studio-ops/cognito",
        "/ar-portal/actuator/health",
        "/ar-portal/studio/ca/riskemail",
        "/ar-portal/studio/ca/riskemail/download",
        "/auth",
        "/ar-portal/customer-studio/servicerequest/burbank",
        "/ar-portal/customer-studio/servicerequest/costume",
        "/ar-portal/customer-studio/servicerequest/hotlock"
    };

    public static final String AUTH_API = "/customer-portal/auth";

    /**
     * Get the list of whitelisted API paths.
     *
     * @return array of whitelisted paths
     */
    public static String[] getArray() {
        return AUTH_WHITELIST;
    }
}
