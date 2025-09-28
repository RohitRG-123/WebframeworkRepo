package com.myfiles.ms.common.constants;

/**
 * Common constants used by microservices.
 * 
 * @author ROHAN
 */
public class AppConstants {

    // Header Param to group request/event log based on correlation id
    public static final String HEADER_KEY_CORRELATION = "X-Correlation-Id";

    // Header Param to get Channel Type (Expected value to be enum of type ChannelType)
    public static final String HEADER_KEY_CLIENT_ROLES = "X-Client-Roles";

    // Header Param to get the request locale
    public static final String HEADER_KEY_LOCALE = "Locale";

    public static final String SUCCESS_MSG = "SUCCESS";
    public static final String REGISTERED = "Registered";
    public static final String ASSOCIATED = "Associated";
    public static final String SYSTEM_ACCOUNT = "system";
    public static final String ANONYMOUS_USER = "anonymoususer";
    public static final String ALL_CHANNEL = "ALL";

    // Header constant for origin source
    public static final String HEADER_KEY_ORIGIN_SOURCE = "X-Origin-Source";

    // Header constant for Origin IP address
    public static final String HEADER_KEY_ORIGIN_IP = "X-Forwarded-For";

    // Header constant for proxy user
    public static final String HEADER_KEY_PROXY_USER = "proxyUser";

    // Header constant for principal
    public static final String HEADER_KEY_PRINCIPAL_NAME = "X-Principal";

    // JMS group ID header
    public static final String JMSX_GROUP_ID = "JMSXGroupID";

    // Wild card string (assuming this was intended to be used somewhere)
    public static final String WILD_CARD = "*";

    // Header constant for content type
    public static final String HEADER_KEY_CONTENT_TYPE = "Content-Type";

    // Role constants
    public static final String ROLE_SUPER_USER = "ROLE_SUPER_USER";
    public static final String ROLE_ADMIN = "ROLE_ADMIN";

    // Header constant for Authorization - JWT token
    public static final String AUTHORIZATION = "Authorization";

    // User profile header
    public static final String USER_PROFILE = "User-Profile";

    // Basic auth type
    public static final String BASIC = "Basic";

    // API key header
    public static final String API_KEY = "APIKEY";

    // Allowed password characters (fixed typo and removed incomplete characters)
    public static final String PASSWORD_CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

}
