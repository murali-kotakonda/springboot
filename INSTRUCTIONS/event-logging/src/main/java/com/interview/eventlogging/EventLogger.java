package com.interview.eventlogging;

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
        Map<String, Object> output = new TreeMap<>();
        fields.forEach((key, value) -> output.put(key, properties.getMaskedFields().contains(key) ? "***" : value));
        LOG.info("[{}] {} {}", properties.getPrefix(), event, output);
    }
}
