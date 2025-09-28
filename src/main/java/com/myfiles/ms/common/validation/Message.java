package com.myfiles.ms.common.validation;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Message class that encapsulates all kinds of messages: errors, warnings, information, confirmations.
 * Each message information is put in the MessageData class.
 * 
 * @author ROHAN
 * @version 1.0
 */
public class Message implements Serializable {

    private static final long serialVersionUID = 2430575972783824296L;

    // All kinds of message data populated by service layer
    private final List<MessageData> messageDataList = new ArrayList<>();

    private boolean numbered;

    /**
     * Adds a single message to the list.
     *
     * @param msgData MessageData object
     */
    public void addMessage(MessageData msgData) {
        messageDataList.add(msgData);
    }

    /**
     * Adds a collection of MessageData objects to the list.
     *
     * @param msgDataList List of MessageData objects
     */
    public void addMessageDataList(List<MessageData> msgDataList) {
        this.messageDataList.addAll(msgDataList);
    }

    /**
     * Returns the list of all message data.
     *
     * @return List of MessageData
     */
    public List<MessageData> getMessageDataList() {
        return messageDataList;
    }

    /**
     * Checks if the list has any confirmation messages.
     *
     * @return true if confirmation message exists
     */
    public boolean hasConfirmation() {
        for (MessageData messageData : messageDataList) {
            if (MessageData.CONFIRMATION.equals(messageData.getMessageType())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns a list of confirmation messages.
     *
     * @return List of confirmation MessageData
     */
    public List<MessageData> getConfMessages() {
        List<MessageData> confMessageDataList = new ArrayList<>();
        for (MessageData messageData : messageDataList) {
            if (MessageData.CONFIRMATION.equals(messageData.getMessageType())) {
                confMessageDataList.add(messageData);
            }
        }
        return confMessageDataList;
    }

    /**
     * Returns a list of information messages.
     *
     * @return List of information MessageData
     */
    public List<MessageData> getInfoMessages() {
        List<MessageData> infoMessageDataList = new ArrayList<>();
        for (MessageData messageData : messageDataList) {
            if (MessageData.INFORMATION.equals(messageData.getMessageType())) {
                infoMessageDataList.add(messageData);
            }
        }
        return infoMessageDataList;
    }

    /**
     * Returns a list of error messages.
     *
     * @return List of error MessageData
     */
    public List<MessageData> getErrorMessages() {
        List<MessageData> errorMessageDataList = new ArrayList<>();
        for (MessageData messageData : messageDataList) {
            if (MessageData.ERROR.equals(messageData.getMessageType())) {
                errorMessageDataList.add(messageData);
            }
        }
        return errorMessageDataList;
    }

    /**
     * Returns a list of warning messages.
     *
     * @return List of warning MessageData
     */
    public List<MessageData> getWarningMessages() {
        List<MessageData> warningMessageDataList = new ArrayList<>();
        for (MessageData messageData : messageDataList) {
            if (MessageData.WARNING.equals(messageData.getMessageType())) {
                warningMessageDataList.add(messageData);
            }
        }
        return warningMessageDataList;
    }

    /**
     * Gets the numbered flag.
     *
     * @return true if messages are numbered
     */
    public boolean isNumbered() {
        return numbered;
    }

    /**
     * Sets the numbered flag.
     *
     * @param numbered true if messages should be numbered
     */
    public void setNumbered(boolean numbered) {
        this.numbered = numbered;
    }
}
