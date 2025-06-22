package de.fhms.sweng.contactlist;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.retry.annotation.EnableRetry;

/**
 * Main entry point for the Contactlist Spring Boot application.
 * <p>
 * Enables Feign clients for external API communication and retry support for resilience.
 * </p>
 */
@SpringBootApplication
@EnableFeignClients
@EnableRetry
public class ContactlistApplication {

    /**
     * Starts the Contactlist Spring Boot application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(ContactlistApplication.class, args);
    }

}