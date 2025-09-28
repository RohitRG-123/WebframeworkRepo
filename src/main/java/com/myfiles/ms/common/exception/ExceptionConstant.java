package com.myfiles.ms.common.exception;

/**
 * Spring constant is used to declare all the constants 
 * which are used for Spring related configuration parameters.
 * 
 * @author ROHAN
 */
public enum ExceptionConstant {

    REST_CLIENT_CONNECTION_CODE("RC0001"),
    REST_CLIENT_CONNECTION_SUMMARY("Host system is down. Please contact your administrator."),
    
    GENERAL_EXCEPTION_CODE("GE0001"),
    GENERAL_EXCEPTION_CODE_SUMMARY("System is down. Please contact your administrator."),
    
    TECHNICAL_EXCEPTION_CODE("GE0002"),
    TECHNICAL_CODE_SUMMARY("Unable to process the request. Please contact your administrator."),
    
    INSUFFICIENT_PERMISSION("PH0003"),
    
    JSON_PARSING_ERROR_CODE("1508-PARSING-ERROR"),
    JSON_PARSING_ERROR_MESSAGE("Invalid JSON passed. Please try again with correct data."),
    
    QUERY_PARAM_MISSING_ERROR_CODE("QUERY-PARAM-MISSING"),
    QUERY_PARAM_MISSING_ERROR_CODE_SUMMARY("One or more required query parameters are missing."),
    
    REST_METHOD_NOT_SUPPORTED_CODE("R00002"),
    REST_METHOD_NOT_SUPPORTED_SUMMARY("REST method is not supported for this request."),
    
    INVALID_SESSION_ERROR_MESSAGE("Invalid user session."),
    INVALID_ROLE_ERROR_MESSAGE("You are not authorized to view this page."),
    
    ERROR_PUBLISHING_EVENT("Error while publishing the event."),
    VERSION_NOT_SUPPORTED_MESSAGE("Release version is not supported for this request");

    /** Holds the constant property */
    private final String val;

    ExceptionConstant(String val) {
        this.val = val;
    }

    public String getVal() {
        return this.val;
    }
}
