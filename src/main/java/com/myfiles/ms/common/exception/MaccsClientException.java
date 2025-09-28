package com.myfiles.ms.common.exception;

import com.myfiles.ms.common.validation.Message;

/**
 * This exception is thrown for client validation errors in MACCS client.
 * @author ROHAN
 */
public class MaccsClientException extends RuntimeException {

    private static final long serialVersionUID = 575582014352209933L;

    /**
     * Holds the message object which is raised while validation.
     */
    private final Message messages;

    private final String language;

    private final String propertyFile;

    /**
     * Parameterized constructor.
     *
     * @param messages      the validation message
     * @param language      the language of the message
     * @param propertyFile  the property file name
     */
    public MaccsClientException(Message messages, String language, String propertyFile) {
        super();
        this.messages = messages;
        this.language = language;
        this.propertyFile = propertyFile;
    }

    /**
     * Constructor with only message.
     *
     * @param messages the validation message
     */
    public MaccsClientException(Message messages) {
        super();
        this.messages = messages;
        this.language = null;
        this.propertyFile = null;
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
