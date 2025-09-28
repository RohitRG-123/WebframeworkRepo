package com.myfiles.ms.common.mail;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.myfiles.ms.common.dto.RequestDTO;

/**
 * Email details DTO
 * 
 * @author ROHAN
 */
public class WBMail extends RequestDTO implements Serializable {

    private static final long serialVersionUID = 2104398815919576013L;

    private String sender;
    private List<String> toMails;
    private List<String> ccMails;
    private List<String> bccMails;
    private String subject;
    private String contentType;
    private String contentValue;
    private String eventType;
    private String priority;
    private String sendAt;
    private String languageCode;
    private Map<String, String> dynamicData;

    // Getters and Setters (or you can use Lombok @Getter, @Setter if available)

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public List<String> getToMails() {
        return toMails;
    }

    public void setToMails(List<String> toMails) {
        this.toMails = toMails;
    }

    public void addToMail(String toMail) {
        if (this.toMails == null) {
            this.toMails = new ArrayList<>();
        }
        this.toMails.add(toMail);
    }

    public List<String> getCcMails() {
        return ccMails;
    }

    public void setCcMails(List<String> ccMails) {
        this.ccMails = ccMails;
    }

    public void addCcMail(String ccMail) {
        if (this.ccMails == null) {
            this.ccMails = new ArrayList<>();
        }
        this.ccMails.add(ccMail);
    }

    public List<String> getBccMails() {
        return bccMails;
    }

    public void setBccMails(List<String> bccMails) {
        this.bccMails = bccMails;
    }

    public void addBccMail(String bccMail) {
        if (this.bccMails == null) {
            this.bccMails = new ArrayList<>();
        }
        this.bccMails.add(bccMail);
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public String getContentValue() {
        return contentValue;
    }

    public void setContentValue(String contentValue) {
        this.contentValue = contentValue;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getSendAt() {
        return sendAt;
    }

    public void setSendAt(String sendAt) {
        this.sendAt = sendAt;
    }

    public String getLanguageCode() {
        return languageCode;
    }

    public void setLanguageCode(String languageCode) {
        this.languageCode = languageCode;
    }

    public Map<String, String> getDynamicData() {
        return dynamicData;
    }

    public void setDynamicData(Map<String, String> dynamicData) {
        this.dynamicData = dynamicData;
    }
}
