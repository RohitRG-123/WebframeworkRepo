package com.myfiles.ms.common.listener.event.model;

import java.io.Serializable;
import lombok.Data;
import lombok.Builder;

/**
 * Model class for representing an Adhoc Event.
 * @author ROHAN
 */
@Data
@Builder
public class AdhocEvent implements Serializable {

    private static final long serialVersionUID = 2583854347995205315L;

    private String domain;
    private String subDomain;
    private String eventName;
    private String eventType;
    private String eventBody;
    private boolean isBase64;
}
