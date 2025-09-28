package com.myfiles.ms.common.exception;

import com.myfiles.ms.common.validation.Message;

/**
 * This exception is thrown when the input criteria is not met or there is an issue
 * in the input provided to the process. The main use of this class is in request validation.
 * 
 * @author ROHAN
 */
public class BusinessValidationException extends RuntimeException {

    private static final long serialVersionUID = 3028336643010836881L;

    /** Holds the message object which is raised during validation */
    private Message messages;

    private String language;

    private String propertyFile;

    /**
     * Parameterized constructor
     * 
     * @param message the validation message
     * @param language the language code
     * @param propertyFile the property file name
     */
    public BusinessValidationException(Message message, String language, String propertyFile) {
        super();
        this.messages = message;
        this.language = language;
        this.propertyFile = propertyFile;
    }

    /**
     * Constructor with message only
     * 
     * @param message the validation message
     */
    public BusinessValidationException(Message message) {
        super();
        this.messages = message;
    }

    public Message getMessages() {
        return messages;
    }

    public String getLanguage() {
        return language;
    }

    public String getPropertyFile() {
        return propertyFile;
    }
}
