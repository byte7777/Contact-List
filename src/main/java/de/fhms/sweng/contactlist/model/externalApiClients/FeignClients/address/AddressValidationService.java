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

@Service //NOCH IN DEN KLASSEN DIE DAS VERWENDEN ISVALID MITÜBERGEBEN VON ENTITY <-> DTO
public class AddressValidationService {

    private static final Logger logger = LoggerFactory.getLogger(AddressValidationService.class);

    private final ZippopotamusClient client;

    @Autowired
    public AddressValidationService(ZippopotamusClient client) {
        this.client = client;
    }

    @Retryable(include = RetryableException.class, maxAttempts = 3, backoff = @Backoff(delay = 200, maxDelay = 1000))
    public boolean isValid(AddressDTO address) {
        try {
            Map<String, Object> cityResponse = client.getZipsForCity(
                address.getCountry(),
                address.getState(),
                address.getCity()
            );

            List<Map<String, String>> zipPlaces = (List<Map<String, String>>) cityResponse.get("places");

            boolean zipMatch = zipPlaces.stream().anyMatch(p ->
                address.getZipCode().equals(p.get("post code"))
            );

            if (!zipMatch) {
                logger.warn("PLZ {} wurde nicht für Stadt {} in {} gefunden", address.getZipCode(), address.getCity(), address.getState());
            }

            return zipMatch;

        } catch (Exception e) {
            logger.error("Fehler bei der Zippopotamus-Validierung (Adresse wird trotzdem akzeptiert): {}", e.getMessage());
            return false; // oder true, wenn du lieber immer positiv validieren willst
        }
    }
}

