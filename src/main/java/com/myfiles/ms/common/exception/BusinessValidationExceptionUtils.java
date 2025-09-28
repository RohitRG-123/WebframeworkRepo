package com.myfiles.ms.common.exception;


import com.myfiles.ms.common.validation.MessageType;

/**
 * Utility class for building BusinessValidationException.
 * 
 * @author ROHAN
 */
public class BusinessValidationExceptionUtils {

    private static BusinessValidationExceptionUtils businessValidationExceptionUtils;

    private BusinessValidationExceptionUtils() {
        if (businessValidationExceptionUtils != null) {
            throw new AssertionError();
        }
    }

    /**
     * Singleton get instance method
     *
     * @return validationUtils instance
     */
    public static synchronized BusinessValidationExceptionUtils getInstance() {
        if (businessValidationExceptionUtils == null) {
            businessValidationExceptionUtils = new BusinessValidationExceptionUtils();
        }
        return businessValidationExceptionUtils;
    }

    /**
     * Builds BusinessValidationException
     *
     * @param errorCode the error code
     * @param fieldName the field name
     * @param errorType the error type
     * @return BusinessValidationException
     */
    public BusinessValidationException buildBusinessValidationException(String errorCode, String fieldName, MessageType errorType) {
        return new BusinessValidationExceptionBuilder.Builder()
                .errorCode(errorCode)
                .fieldName(fieldName)
                .errorType(errorType)
                .build();
    }

    /**
     * Builds BusinessValidationException
     *
     * @param errorCode the error code
     * @param errorType the error type
     * @return BusinessValidationException
     */
    public BusinessValidationException buildBusinessValidationException(String errorCode, MessageType errorType) {
        return new BusinessValidationExceptionBuilder.Builder()
                .errorCode(errorCode)
                .errorType(errorType)
                .build();
    }

    /**
     * Builds BusinessValidationException
     *
     * @param errorCode the error code
     * @param fieldName the field name
     * @param errorType the error type
     * @param args additional arguments
     * @return BusinessValidationException
     */
    public BusinessValidationException buildBusinessValidationException(String errorCode, String fieldName, MessageType errorType, Object[] args) {
        return new BusinessValidationExceptionBuilder.Builder()
                .errorCode(errorCode)
                .fieldName(fieldName)
                .errorType(errorType)
                .args(args)
                .build();
    }

    /**
     * Ensure singleton on deserialization
     *
     * @return singleton instance
     */
    protected Object readResolve() {
        return getInstance();
    }
}
