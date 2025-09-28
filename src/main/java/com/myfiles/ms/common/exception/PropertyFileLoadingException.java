package com.myfiles.ms.common.exception;

/**
 * This class is used when there is an issue in loading a resource property file.
 * 
 * @author ROHAN
 */
public class PropertyFileLoadingException extends RuntimeException {

    private static final long serialVersionUID = -4460537230753930153L;

    /**
     * This constructor is used when both message and cause are provided to report the exception.
     *
     * @param message holds the exception message
     * @param cause object of Throwable
     */
    public PropertyFileLoadingException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * This constructor is used when only message is provided to report the exception.
     *
     * @param message holds the exception message
     */
    public PropertyFileLoadingException(String message) {
        super(message);
    }

    /**
     * This constructor is used when only cause is provided to report the exception.
     *
     * @param cause object of Throwable
     */
    public PropertyFileLoadingException(Throwable cause) {
        super(cause);
    }
}
