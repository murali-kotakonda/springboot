package com.interview.loandesk.config;

import com.interview.eventlogging.EventLogger;
import com.interview.eventlogging.EventLoggingProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LoggingConfig {

    @Bean
    public EventLogger loanEventLogger() {
        EventLoggingProperties properties = new EventLoggingProperties();
        properties.setPrefix("LOAN-DESK");
        return new EventLogger(properties);
    }
}
