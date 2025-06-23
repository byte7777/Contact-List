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
 * Provides a fallback implementation if the address API is unavailable.
 */
@Component
public class ZippopotamusClientFallbackFactory implements FallbackFactory<ZippopotamusClient> {

    private static final Logger logger = LoggerFactory.getLogger(ZippopotamusClientFallbackFactory.class);

    /**
     * Returns a fallback instance of {@link ZippopotamusClient} if the remote call fails.
     *
     * @param cause the exception that caused the fallback
     * @return a fallback implementation of ZippopotamusClient
     */
    @Override
    public ZippopotamusClient create(Throwable cause) {
        return (country, zipCode) -> {
            logger.warn(
                "Fallback aktiviert für getZipsForPostcode({}, {}): {}",
                country, zipCode, (cause != null ? cause.toString() : "unbekannt")
            );
            Map<String, Object> fallback = new HashMap<>();
            fallback.put("places", Collections.emptyList());
            fallback.put("message", "Fallback aktiv: Rückwärtssuche nicht möglich");
            return fallback;
        };
    }
}
