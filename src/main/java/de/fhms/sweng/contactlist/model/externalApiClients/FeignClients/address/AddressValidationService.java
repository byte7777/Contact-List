package de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.address;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.outbound.externAPI.address.ZippopotamusClient;
import feign.RetryableException;

/**
 * Service for validating addresses using the Zippopotamus external API.
 * Uses the two-parameter endpoint country/zipCode.
 */
@Service
public class AddressValidationService {

    private static final Logger logger = LoggerFactory.getLogger(AddressValidationService.class);

    private final ZippopotamusClient client;

    @Autowired
    public AddressValidationService(ZippopotamusClient client) {
        this.client = client;
    }

    /**
     * Validates the address by checking if the city in the API result matches the provided city.
     * @param address The address to validate.
     * @return true if city matches, false otherwise.
     */
    @Retryable(include = RetryableException.class, maxAttempts = 3, backoff = @Backoff(delay = 200, maxDelay = 1000))
    public boolean isValid(AddressDTO address) {
        try {
            Map<String, Object> zipResponse = client.getZipsForPostcode(
                    address.getCountry(),
                    address.getZipCode()
            );

            @SuppressWarnings("unchecked")
            List<Map<String, Object>> places = (List<Map<String, Object>>) zipResponse.get("places");

            if (places == null || places.isEmpty()) {
                logger.warn("Keine Orte für {} {} gefunden", address.getCountry(), address.getZipCode());
                return false;
            }

            boolean cityMatch = places.stream().anyMatch(p -> {
                Object cityObj = p.get("place name");
                return cityObj != null && address.getCity() != null
                        && address.getCity().equalsIgnoreCase(cityObj.toString());
            });

            if (!cityMatch) {
                logger.warn("Stadt {} wurde nicht für PLZ {} gefunden", address.getCity(), address.getZipCode());
            }

            return cityMatch;
        } catch (Exception e) {
            logger.error("Fehler bei der Zippopotamus-Validierung (Adresse wird trotzdem akzeptiert): {}", e.getMessage());
            return false;
        }
    }
}
