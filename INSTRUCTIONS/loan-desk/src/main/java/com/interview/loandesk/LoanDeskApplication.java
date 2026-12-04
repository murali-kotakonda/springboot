package com.interview.loandesk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class LoanDeskApplication {

    public static void main(String[] args) {
        SpringApplication.run(LoanDeskApplication.class, args);
    }
}
