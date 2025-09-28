package com.myfiles.ms.common.exception;

import lombok.Getter;

/**
 * This exception is thrown whenever a system exception occurs,
 * i.e. an exception when performing an operation to invoke or call
 * a third-party or remote server operation.
 * 
 * @author ROHAN
 */
@Getter
public class SystemException extends RuntimeException {

    private static final long serialVersionUID = 4462736229055600723L;

    /**
     * Error code for message text.
     */
    private final String errorCode;

    /**
     * Args for message text placeholders.
     */
    private final Object[] args;

    /**
     * Parameterized constructor with message only.
     *
     * @param message the description of the exception
     */
    public SystemException(final String message) {
        super(message);
        this.errorCode = null;
        this.args = null;
    }

    /**
     * Parameterized constructor with message and cause.
     *
     * @param message the description of the exception
     * @param cause the cause of the exception
     */
    public SystemException(final String message, final Throwable cause) {
        super(message, cause);
        this.errorCode = null;
        this.args = null;
    }

    /**
     * Parameterized constructor with errorCode and message.
     *
     * @param errorCode error code associated with the exception
     * @param message the description of the exception
     */
    public SystemException(final String errorCode, final String message) {
        super(message);
        this.errorCode = errorCode;
        this.args = null;
    }

    /**
     * Parameterized constructor with errorCode, message, and args.
     *
     * @param errorCode error code associated with the exception
     * @param message the description of the exception
     * @param args array of arguments for the message placeholders
     */
    public SystemException(final String errorCode, final String message, final Object[] args) {
        super(message);
        this.errorCode = errorCode;
        this.args = args;
    }

    /**
     * Static factory method to create an instance with message.
     *
     * @param message the description of the exception
     * @return an instance of SystemException
     */
    public static SystemException getInstance(final String message) {
        return new SystemException(message);
    }

    /**
     * Static factory method to create an instance with message and cause.
     *
     * @param message the description of the exception
     * @param cause the cause of the exception
     * @return an instance of SystemException
     */
    public static SystemException getInstance(final String message, final Throwable cause) {
        return new SystemException(message, cause);
    }

    /**
     * Static factory method to create an instance with errorCode and message.
     *
     * @param errorCode the error code related to the exception
     * @param message the description of the exception
     * @return an instance of SystemException
     */
    public static SystemException getInstance(final String errorCode, final String message) {
        return new SystemException(errorCode, message);
    }
}
