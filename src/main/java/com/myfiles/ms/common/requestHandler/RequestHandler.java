package com.myfiles.ms.common.requestHandler;

/**
 * This interface contains abstract methods which are part of the request life cycle.
 * 
 * @param <T1> input type
 * @param <T2> output type
 * 
 * @author ROHAN
 */
public interface RequestHandler<T1, T2> {

    /**
     * The starting point of the request life cycle.
     * Calls other methods as part of the request life cycle.
     * 
     * @param input the request input
     * @return the response
     */
    T2 handler(T1 input);

    /**
     * Method for input validation.
     * Can be overridden as needed.
     * 
     * @param input the request input
     */
    default void doValidation(T1 input) {
        // Default no-op validation
    }

    /**
     * Method to indicate whether authorization should be checked.
     * Can be overridden as needed.
     * 
     * @param authorization true if authorization is required
     */
    default void authorization(boolean authorization) {
        // Default no-op
    }
}
