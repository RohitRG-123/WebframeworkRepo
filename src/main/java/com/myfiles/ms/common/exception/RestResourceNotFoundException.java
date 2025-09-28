package com.myfiles.ms.common.exception;

import com.myfiles.ms.common.validation.Message;

/**
 * This exception is thrown when the resource does not exist in the database.
 * 
 * @author ROHAN
 */
public class RestResourceNotFoundException extends RuntimeException {

    private static final long serialVersionUID = -6554422573738537404L;

    /**
     * The message object which is raised during validation.
     */
    private final Message messages;

    /**
     * The language of the error message.
     */
    private final String language;

    /**
     * Parameterized constructor with message and language.
     *
     * @param messages the validation message
     * @param language the language
     */
    public RestResourceNotFoundException(Message messages, String language) {
        super();
        this.messages = messages;
        this.language = language;
    }

    /**
     * Parameterized constructor with message only.
     *
     * @param messages the validation message
     */
    public RestResourceNotFoundException(Message messages) {
        super();
        this.messages = messages;
        this.language = null;
    }

    public Message getMessages() {
        return messages;
    }

    public String getLanguage() {
        return language;
    }
}
