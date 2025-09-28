package com.myfiles.ms.common.config;

import java.util.Map;

import org.slf4j.MDC;
import org.springframework.core.task.TaskDecorator;

/**
 * Task Decorator class to set Web MDC data in asynchronous threads for logging/tracing.
 * This ensures that logging context is propagated to async threads.
 * 
 * @author ROHAN
 */
public class MdcTaskDecorator implements TaskDecorator {

    /**
     * Decorate the given Runnable to copy MDC context to async threads.
     *
     * @param runnable the original task
     * @return the decorated Runnable with MDC context
     */
    @Override
    public Runnable decorate(Runnable runnable) {
        // Get current thread's MDC context map
        Map<String, String> contextMap = MDC.getCopyOfContextMap();

        return () -> {
            try {
                // Set MDC context for the async thread
                if (contextMap != null) {
                    MDC.setContextMap(contextMap);
                }
                runnable.run();
            } finally {
                // Clear MDC after execution
                MDC.clear();
            }
        };
    }
}
