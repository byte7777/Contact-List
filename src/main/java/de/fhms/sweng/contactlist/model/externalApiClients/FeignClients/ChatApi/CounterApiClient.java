package de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.ChatApi;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Feign client for communicating with the Counter API.
 * Provides a method to publish the message counter for a user.
 */
@FeignClient(
    name = "Counter",
    url = "" //TODO add 
)
@Component
public interface CounterApiClient {

    Logger LOGGER = LoggerFactory.getLogger(CounterApiClient.class);

    /**
     * Publishes the message counter for a specific user.
     *
     * @param id The ID of the user.
     * @param messageCounter The message counter value to publish.
     */
    @GetMapping("/rest/counter") //TODO add
    default void publishMessageCounter(int id, int messageCounter) {
        LOGGER.trace("Called publishMessageCounter with id: {}, messageCounter: {}", id, messageCounter);
        // This is a Feign client method; actual implementation is handled by Feign.
    }
}