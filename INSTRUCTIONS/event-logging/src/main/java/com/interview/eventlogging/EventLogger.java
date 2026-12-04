package com.interview.eventlogging;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EventLogger {

    private static final Logger LOG = LoggerFactory.getLogger(EventLogger.class);

    private final EventLoggingProperties properties;

    public EventLogger(EventLoggingProperties properties) {
        this.properties = properties;
    }

    public void log(String event, Map<String, ?> fields) {
        if (!properties.isEnabled()) {
            return;
        }
        LOG.info("[{}] {} {}", properties.getPrefix(), event, mask(fields));
    }

    /** Logs an error message only. The message may be null. */
    public void logError(String message) {
        error(message, null);
    }

    /** Logs an error message with optional fields. The map may be null or empty. */
    public void error(String message, Map<String, ?> fields) {
        if (!properties.isEnabled()) {
            return;
        }
        LOG.error("[{}] {} {}", properties.getPrefix(), message == null ? "" : message, mask(fields));
    }

    private Map<String, Object> mask(Map<String, ?> fields) {
        Map<String, Object> output = new TreeMap<>();
        if (fields == null || fields.isEmpty()) {
            return output;
        }
        List<String> masked = properties.getMaskedFields();
        fields.forEach((key, value) -> {
            if (key != null) {
                output.put(key, masked != null && masked.contains(key) ? "***" : value);
            }
        });
        return output;
    }
}
