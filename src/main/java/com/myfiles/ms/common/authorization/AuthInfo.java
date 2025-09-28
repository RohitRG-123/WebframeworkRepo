package com.myfiles.ms.common.authorization;

import java.io.Serializable;

import com.myfiles.ms.common.dto.RequestDTO;
import com.myfiles.ms.common.dto.UserProfileAuthDTO;

import lombok.Getter;
import lombok.Setter;
import lombok.Builder;

/**
 * This class contains the authorization information which is passed along with the input.
 * 
 * @author ROHAN
 */
@Getter
@Setter
@Builder
public class AuthInfo implements Serializable {

    private static final long serialVersionUID = 407316486557034927L;

    /** Roles of the login customer */
    private UserProfileAuthDTO userProfileAuthDTO;

    /** User ID of authorization */
    private String authorizationId;

    /** Correlation ID of the request */
    private RequestDTO requestDto;
}
