package com.myfiles.ms.common.exception;

/**
 * This exception is thrown when the user tries to access the API
 * and the version is not supported in the current release.
 * 
 * @author ROHAN
 */
public class VersionNotSupportedException extends RuntimeException {

    private static final long serialVersionUID = 2696793069315901255L;

    /**
     * Default constructor.
     */
    public VersionNotSupportedException() {
        super();
    }

    /**
     * Constructor with message.
     *
     * @param message the exception message
     */
    public VersionNotSupportedException(String message) {
        super(message);
    }

    /**
     * Constructor with message and cause.
     *
     * @param message the exception message
     * @param cause the cause of the exception
     */
    public VersionNotSupportedException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructor with cause.
     *
     * @param cause the cause of the exception
     */
    public VersionNotSupportedException(Throwable cause) {
        super(cause);
    }
}
