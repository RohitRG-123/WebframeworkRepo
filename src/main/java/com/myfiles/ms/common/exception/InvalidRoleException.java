package com.myfiles.ms.common.exception;

/**
 * This exception is thrown when user action is not matched with the defined user permissions.
 * 
 * @author ROHAN
 */
public class InvalidRoleException extends RuntimeException {

    private static final long serialVersionUID = 1009735677169613973L;

    public InvalidRoleException() {
        super();
    }

    public InvalidRoleException(String message) {
        super(message);
    }

    public InvalidRoleException(String message, Throwable cause) {
        super(message, cause);
    }

    public InvalidRoleException(Throwable cause) {
        super(cause);
    }
}
