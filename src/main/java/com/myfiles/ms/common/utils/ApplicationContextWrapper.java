package com.myfiles.ms.common.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

/**
 * ApplicationContextWrapper class to get bean injection.
 * This class is an adapter for ApplicationContext providing capability to mock it
 * in unit tests without needing to load up the full Spring context.
 * 
 * @author ROHAN
 */
@Component
public class ApplicationContextWrapper {

    @Autowired
    private ApplicationContext context;

    /**
     * Adapter method to get the specified Bean type object, wrapping context.getBean method.
     * To be used where manual bean injection is needed instead of directly using ApplicationContext.
     * 
     * @param <T> the required type
     * @param requiredType the class type of the required bean
     * @return the required bean instance
     */
    public <T> T getBean(Class<T> requiredType) {
        return context.getBean(requiredType);
    }
}
