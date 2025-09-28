package com.myfiles.ms.common.exception;

import com.myfiles.ms.common.validation.Message;

/**
 * This exception is thrown when the input criteria is not met or there is
 * an issue in the input provided to process. The main use of this class
 * is in request validation.
 * 
 * @author ROHAN
 */
public class ValidationException extends RuntimeException {

    private static final long serialVersionUID = 890807732883576355L;

    /**
     * The message object which is raised during validation.
     */
    private final Message messages;

    /**
     * Parameterized constructor.
     *
     * @param messages the validation message
     */
    public ValidationException(Message messages) {
        super();
        this.messages = messages;
    }

    /**
     * Getter for validation message.
     *
     * @return the validation message
     */
    public Message getMessages() {
        return messages;
    }
}
