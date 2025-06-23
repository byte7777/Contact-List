package de.fhms.sweng.contactlist.model.api.AddressValidtator;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Map;

import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.address.AddressValidationService;
import de.fhms.sweng.contactlist.outbound.externAPI.address.ZippopotamusClient;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AddressValidationServiceTest {

    private ZippopotamusClient client;
    private AddressValidationService service;

    @BeforeEach
    void setUp() {
        client = mock(ZippopotamusClient.class);
        service = new AddressValidationService(client);
    }


    @Test
    void isValid_returnsFalse_whenZipDoesNotMatch() {
        AddressDTO address = new AddressDTO();
        address.setCountry("DE");
        address.setZipCode("99999"); // gibt es nicht

        Map<String, Object> response = Map.of(
                "places", List.of(
                        Map.of("post code", "70173"),
                        Map.of("post code", "70174")
                )
        );
        when(client.getZipsForPostcode("DE", "99999")).thenReturn(response);

        assertFalse(service.isValid(address));
    }

    @Test
    void isValid_returnsFalse_onException() {
        AddressDTO address = new AddressDTO();
        address.setCountry("DE");
        address.setZipCode("70173");

        when(client.getZipsForPostcode(anyString(), anyString()))
                .thenThrow(new RuntimeException("Service unavailable"));

        assertFalse(service.isValid(address));
    }
}
