package de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.address;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

import de.fhms.sweng.contactlist.model.Exception.ExternalApiRuntimeException;
import feign.FeignException;
import feign.RetryableException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class ZippopotamusClientFallbackFactory implements FallbackFactory<ZippopotamusClient> {

    private static final Logger logger = LoggerFactory.getLogger(ZippopotamusClientFallbackFactory.class);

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
