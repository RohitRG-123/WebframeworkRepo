package com.myfiles.ms.common.utils;

import com.myfiles.ms.common.dto.RequestDTO;

/**
 * ThreadLocal containing common headers as part of Request.
 * This is used to store and retrieve request-scoped data like headers in a thread-safe manner.
 * 
 * @author ROHAN
 */
public class CurrentCommonHeaders {

    private static final ThreadLocal<RequestDTO> threadLocalCommonHeaders = new ThreadLocal<>();

    /**
     * Retrieve the current thread's RequestDto.
     * 
     * @return the RequestDto for the current thread, or null if not set
     */
    public static RequestDTO get() {
        return threadLocalCommonHeaders.get();
    }

    /**
     * Set the RequestDto for the current thread.
     * 
     * @param requestDto the RequestDto to set
     */
    public static void set(RequestDTO requestDto) {
        threadLocalCommonHeaders.set(requestDto);
    }

    /**
     * Clear the RequestDto for the current thread.
     */
    public static void clear() {
        threadLocalCommonHeaders.remove();
    }
}
