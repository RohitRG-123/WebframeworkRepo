package com.myfiles.ms.common.listener.event.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * Domain object for the Event.
 * 
 * @author ROHAN
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BusinessEvent implements Serializable {

    private static final long serialVersionUID = 6497017016159986916L;

    /** Unique field as an identifier. */
    @JsonProperty("eventID")
    private String eventID;

    /** Field used for grouping of messages. */
    @JsonProperty("messageGroupID")
    private String messageGroupID;

    /** Time at which the event is created. */
    @JsonProperty("eventCreationTime")
    private String eventCreationTime;

    /** Unique ID sent with the event. */
    @JsonProperty("eventCorrelationID")
    private String eventCorrelationID;

    private String eventOriginationSystem;
    private String eventDomain;
    private String subDomain;
    private String eventType;

    /** The event sub type. */
    private String eventSubType;

    /** The event version. */
    private String eventVersion;

    /** The event body. */
    private String eventBody;

    /** Flag to indicate if the event body is base64 encoded. */
    private boolean isEventBase64;
}
