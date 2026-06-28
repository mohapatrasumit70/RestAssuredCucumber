package com.sumit.api.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Centralized logger provider. Use LoggerUtil.getLogger(YourClass.class)
 * instead of instantiating LogManager directly across the codebase.
 */
public final class LoggerUtil {

    private static final Logger API_TRAFFIC_LOGGER = LogManager.getLogger("API_TRAFFIC");

    private LoggerUtil() {
        // utility class
    }

    public static Logger getLogger(Class<?> clazz) {
        return LogManager.getLogger(clazz);
    }

    /** Dedicated logger that writes only to logs/api-traffic.log for request/response audit trail. */
    public static Logger getApiTrafficLogger() {
        return API_TRAFFIC_LOGGER;
    }
}
