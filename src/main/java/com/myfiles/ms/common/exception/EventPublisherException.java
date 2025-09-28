package com.myfiles.ms.common.exception;

/**
 * This exception is thrown whenever a business exception occurs,
 * i.e., an exception when performing an operation in the business validation.
 * 
 * @author ROHAN
 */
public class EventPublisherException extends RuntimeException {

    private static final long serialVersionUID = 6437199107326301638L;

    /** Error code for exception */
    private String errorCode;

    /** Holds the array of object type for additional context */
    private Object[] args;

    /**
     * Parameterized constructor
     * 
     * @param message The description of the exception
     */
    public EventPublisherException(final String message) {
        super(message);
    }

    /**
     * Parameterized constructor
     * 
     * @param message The description of the exception
     * @param cause The cause of the exception
     */
    public EventPublisherException(final String message, final Throwable cause) {
        super(message, cause);
    }

    /**
     * Parameterized constructor
     * 
     * @param errorCode Error code associated with the exception
     * @param message The description of the exception
     */
    public EventPublisherException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    /**
     * Parameterized constructor
     * 
     * @param errorCode Error code associated with the exception
     * @param message The description of the exception
     * @param args Additional arguments
     */
    public EventPublisherException(String errorCode, String message, Object[] args) {
        super(message);
        this.errorCode = errorCode;
        this.args = args;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public Object[] getArgs() {
        return args;
    }

    /** 
     * Factory methods
     */
    public static EventPublisherException getInstance(final String message) {
        return new EventPublisherException(message);
    }

    public static EventPublisherException getInstance(final String message, final Throwable cause) {
        return new EventPublisherException(message, cause);
    }

    public static EventPublisherException getInstance(final String errorCode, final String message) {
        return new EventPublisherException(errorCode, message);
    }

    public static EventPublisherException getInstance(final String errorCode, final String message, final Object[] args) {
        return new EventPublisherException(errorCode, message, args);
    }
}
