package de.fhms.sweng.contactlist.outbound.externAPI.address;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.address.ZippopotamusClientFallbackFactory;

/**
 * Feign client for accessing the Zippopotam.us API to retrieve postal codes for a given city.
 * Provides a method to look up zip codes by country, state, and city.
 * Uses a fallback factory for error handling and service unavailability.
 */
@FeignClient(
    name = "zippopotamusClient",
    url = "https://api.zippopotam.us",
    fallbackFactory = ZippopotamusClientFallbackFactory.class
)
public interface ZippopotamusClient {

    /**
     * Retrieves postal code information for the specified country, state, and city.
     *
     * @param country the country code (e.g., "de" for Germany)
     * @param state   the state or region
     * @param city    the city name
     * @return a map containing postal code information and places
     */
    @GetMapping("/{country}/{state}/{city}")
    Map<String, Object> getZipsForCity(@PathVariable("country") String country,
                                       @PathVariable("state") String state,
                                       @PathVariable("city") String city);
}