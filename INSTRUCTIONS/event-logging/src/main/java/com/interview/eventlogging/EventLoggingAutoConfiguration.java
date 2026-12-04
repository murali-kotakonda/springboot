package com.interview.eventlogging;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(EventLoggingProperties.class)
public class EventLoggingAutoConfiguration {

    @Bean
    public EventLogger eventLogger(EventLoggingProperties properties) {
        return new EventLogger(properties);
    }
}
