package com.myfiles.ms.common.dto;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.myfiles.ms.common.constants.ChannelType;
import com.myfiles.ms.common.constants.OriginSource;

import lombok.Data;

/**
 * Base Request DTO with default expected headers or common attributes 
 * expected to come in each request.
 * @author ROHAN
 */
@Data
public class RequestDTO implements Serializable {

    private static final long serialVersionUID = -3594955324765679074L;

    // To hold channel ID for business logic processing; can be web, pos, iOS, android, etc.
    @JsonIgnore
    protected String channelName;

    // To hold correlation ID if coming from Gateway
    @JsonIgnore
    protected String correlationId;

    // To hold the request locale
    @JsonIgnore
    protected String locale;

    @JsonIgnore
    protected OriginSource originSource;

    @JsonIgnore
    protected String originIP;

    @JsonIgnore
    protected ChannelType channelType;

    @JsonIgnore
    protected String proxyUser;

    @JsonIgnore
    protected String[] clientRoles;

    @JsonIgnore
    protected String principal;

    @JsonIgnore
    protected String authorizationToken;

    @JsonIgnore
    protected String apiKey;
}
