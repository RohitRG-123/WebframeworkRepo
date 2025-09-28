package com.myfiles.ms.common.listener.event.model;

import lombok.Data;
import lombok.Builder;
import java.io.Serializable;
import java.util.Map;

/**
 * Represents an Adhoc Event Message, containing the business event and its headers.
 * @author ROHAN
 */
@Data
@Builder
public class AdhocEventMessage implements Serializable {

    private static final long serialVersionUID = 2078879261925493530L;

    /**
     * Field that contains the event, sub-event, body, etc.
     */
    private AdhocEvent businessEvent;

    /**
     * Event headers.
     */
    private Map<String, String> headers;

    public AdhocEventMessage(AdhocEvent businessEvent, Map<String, String> headers) {
        this.businessEvent = businessEvent;
        this.headers = headers;
    }

    public AdhocEventMessage(AdhocEvent businessEvent) {
        this.businessEvent = businessEvent;
    }
}
