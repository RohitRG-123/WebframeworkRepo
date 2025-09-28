package com.myfiles.ms.common.listener.event.model;

import java.io.Serializable;
import java.util.Map;
import lombok.Getter;
import lombok.Setter;

/**
 * This class holds the BusinessEvent and headers associated with the event.
 * 
 *@author ROHAN
 */
@Getter
@Setter
public class EventMessage implements Serializable {

    private static final long serialVersionUID = 2078879261925493530L;

    /** BusinessEvent field contains the event, sub-event, body etc. */
    private BusinessEvent businessEvent;

    /** Event headers field. */
    private Map<String, String> headers;

    public EventMessage(BusinessEvent businessEvent, Map<String, String> headers) {
        this.businessEvent = businessEvent;
        this.headers = headers;
    }

    public EventMessage(BusinessEvent businessEvent) {
        this.businessEvent = businessEvent;
    }
}
