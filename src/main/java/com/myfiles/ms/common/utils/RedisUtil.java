package com.myfiles.ms.common.utils;

import com.google.gson.Gson;
import com.myfiles.ms.common.cache.CachingService;
import com.myfiles.ms.common.constants.AppConstants;
import com.myfiles.ms.common.dto.UserProfileAuthDTO;
import com.myfiles.ms.common.exception.InvalidSessionException;

import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Utility class for getting cache related functionality.
 * 
 * @author ROHAN
 */
@Component
public class RedisUtil {

    @Autowired
    private CachingService<String> cachingService;

    /**
     * Gets the UserProfileAuthDTO from cache using the authorization token in MDC.
     *
     * @return UserProfileAuthDTO
     * @throws InvalidSessionException if no valid user profile found in cache
     */
    public UserProfileAuthDTO getUserProfile() throws InvalidSessionException {
        UserProfileAuthDTO userProfileDTO = null;

        String authToken = MDC.get(AppConstants.AUTHORIZATION);
        String userProfileStr = cachingService.get(authToken, String.class);

        if (userProfileStr == null) {
            throw new InvalidSessionException("Invalid or expired session token.");
        }

        userProfileDTO = new Gson().fromJson(userProfileStr, UserProfileAuthDTO.class);
        return userProfileDTO;
    }
}