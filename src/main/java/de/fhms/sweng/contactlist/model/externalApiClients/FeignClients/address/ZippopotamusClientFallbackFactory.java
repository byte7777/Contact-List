package de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.address;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

import de.fhms.sweng.contactlist.outbound.externAPI.address.ZippopotamusClient;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Fallback factory for the {@link ZippopotamusClient} Feign client.
 * Provides a fallback implementation for the address lookup client in case of errors or service unavailability.
 * Returns an empty list of places and a fallback message when the remote service cannot be reached.
 */
@Component
public class ZippopotamusClientFallbackFactory implements FallbackFactory<ZippopotamusClient> {

    private static final Logger logger = LoggerFactory.getLogger(ZippopotamusClientFallbackFactory.class);

    /**
     * Creates a fallback instance of {@link ZippopotamusClient} that returns default values
     * and logs the cause of the fallback.
     *
     * @param cause the exception that triggered the fallback
     * @return a fallback implementation of ZippopotamusClient
     */
    @Override
    public ZippopotamusClient create(Throwable cause) {
        return new ZippopotamusClient() {
            @Override
            public Map<String, Object> getZipsForCity(String country, String state, String city) {
                logger.warn("Fallback aktiviert für getZipsForCity({}, {}, {}) – Fehler: {}", country, state, city, cause.toString());

                Map<String, Object> fallback = new HashMap<>();
                fallback.put("places", Collections.emptyList());
                fallback.put("message", "Fallback aktiv: Rückwärtssuche nicht möglich");

                return fallback;
            }
        };
    }
}