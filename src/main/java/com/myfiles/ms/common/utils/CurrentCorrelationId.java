package com.myfiles.ms.common.utils;

/**
 * Every request is grouped by CorrelationID used to identify request flow in distributed service calls.
 * This class holds correlationId during the request lifecycle for it to be available 
 * as part of API communication flow (synchronous or asynchronous).
 * 
 * @author ROHAN
 */
public class CurrentCorrelationId {

    private static final ThreadLocal<String> threadLocalCorrelationId = new ThreadLocal<>();

    /**
     * Get the correlation ID for the current thread.
     * 
     * @return the correlation ID, or null if not set
     */
    public static String get() {
        return threadLocalCorrelationId.get();
    }

    /**
     * Set the correlation ID for the current thread.
     * 
     * @param correlationId the correlation ID to set
     */
    public static void set(String correlationId) {
        threadLocalCorrelationId.set(correlationId);
    }

    /**
     * Clear the correlation ID for the current thread.
     */
    public static void clear() {
        threadLocalCorrelationId.remove();
    }
}
