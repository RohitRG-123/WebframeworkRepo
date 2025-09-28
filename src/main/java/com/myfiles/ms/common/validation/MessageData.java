package com.myfiles.ms.common.validation;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Class encapsulates validation and business error related information.
 * 
 * Each message contains the property name, message key, type, params, etc.
 * 
 * @author ROHAN
 */
public class MessageData implements Serializable {

    private static final long serialVersionUID = 4657965097098925520L;

    // Constants for message types
    public static final String ERROR = "E";
    public static final String WARNING = "W";
    public static final String INFORMATION = "I";
    public static final String CONFIRMATION = "C";

    // Message number (default Integer.MIN_VALUE)
    private int messageNumber = Integer.MIN_VALUE;

    // Property name for which the error applies (null means global error)
    private String propertyName;

    // Error key in the resource bundle
    private String messageKey;

    // Replacement parameters for the message
    private final List<ParamInfo> params = new ArrayList<>();

    // Type of the message (error, warning, info, confirmation)
    private MessageType messageType;

    // Identifier value of the error message
    private String identifierValue;

    // Optional args for message formatting
    private Object[] args;

    // --- Constructors ---

    public MessageData(String propertyName, String key, MessageType type) {
        this.propertyName = propertyName;
        this.messageKey = key;
        this.messageType = type;
    }

    public MessageData(String propertyName, String key, MessageType type, String id) {
        this.propertyName = propertyName;
        this.messageKey = key;
        this.messageType = type;
        this.identifierValue = id;
    }

    public MessageData(String propertyName, String key, MessageType type, Object[] args) {
        this.propertyName = propertyName;
        this.messageKey = key;
        this.messageType = type;
        this.args = args;
    }

    public MessageData(String key, MessageType type) {
        this.messageKey = key;
        this.messageType = type;
    }

    // --- Param methods ---

    public void addParams(String paramKey) {
        params.add(new ParamInfo(paramKey, null));
    }

    public void addParamKeys(List<String> list) {
        ParamInfo info = new ParamInfo();
        info.setKeys(list);
        params.add(info);
    }

    public void addParamValue(String value) {
        params.add(new ParamInfo(value));
    }

    public void addParamValues(List<String> values) {
        params.add(new ParamInfo(values));
    }

    // --- Getters and setters ---

    public String getMessageKey() {
        return messageKey;
    }

    public void setMessageKey(String messageKey) {
        this.messageKey = messageKey;
    }

    public String getPropertyName() {
        return propertyName;
    }

    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }

    public List<ParamInfo> getParams() {
        return params;
    }

    public MessageType getMessageType() {
        return messageType;
    }

    public void setMessageType(MessageType messageType) {
        this.messageType = messageType;
    }

    public int getMessageNumber() {
        return messageNumber;
    }

    public void setMessageNumber(int messageNumber) {
        this.messageNumber = messageNumber;
    }

    public String getIdentifierValue() {
        return identifierValue;
    }

    public void setIdentifierValue(String identifierValue) {
        this.identifierValue = identifierValue;
    }

    public Object[] getArgs() {
        return args;
    }

    public void setArgs(Object[] args) {
        this.args = args;
    }

    @Override
    public String toString() {
        return "MessageData [messageNumber=" + messageNumber +
                ", propertyName=" + propertyName +
                ", messageKey=" + messageKey +
                ", params=" + params +
                ", messageType=" + messageType +
                ", args=" + Arrays.toString(args) +
                ", identifierValue=" + identifierValue + "]";
    }
}
