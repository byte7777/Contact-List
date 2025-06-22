package de.fhms.sweng.contactlist.model.api.AddressValidtator;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Map;

import de.fhms.sweng.contactlist.inbound.dto.AddressDTO;
import de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.address.AddressValidationService;
import de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.address.ZippopotamusClient;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

 import feign.Request;
import feign.RetryableException;

class AddressValidationServiceTest {

    @Mock
    private ZippopotamusClient client;
    
    @Mock
    private AddressValidationService service;

    @BeforeEach
    void setUp() {
        client = mock(ZippopotamusClient.class);
        service = new AddressValidationService(client);
    }

    @Test
    void isValid_returnsTrue_whenZipMatches() {
        AddressDTO address = new AddressDTO();
        address.setCountry("DE");
        address.setState("BW");
        address.setCity("Stuttgart");
        address.setZipCode("70173");

        Map<String, Object> response = Map.of(
                "places", List.of(
                        Map.of("post code", "70173"),
                        Map.of("post code", "70174")
                )
        );
        when(client.getZipsForCity("DE", "BW", "Stuttgart")).thenReturn(response);

        assertTrue(service.isValid(address));
    }

    @Test
    void isValid_returnsFalse_whenZipDoesNotMatch() {
        AddressDTO address = new AddressDTO();
        address.setCountry("DE");
        address.setState("BW");
        address.setCity("Stuttgart");
        address.setZipCode("99999"); // gibt es nicht

        Map<String, Object> response = Map.of(
                "places", List.of(
                        Map.of("post code", "70173"),
                        Map.of("post code", "70174")
                )
        );
        when(client.getZipsForCity("DE", "BW", "Stuttgart")).thenReturn(response);

        assertFalse(service.isValid(address));
    }

    @Test
    void isValid_returnsFalse_onException() {
        AddressDTO address = new AddressDTO();
        address.setCountry("DE");
        address.setState("BW");
        address.setCity("Stuttgart");
        address.setZipCode("70173");


    when(client.getZipsForCity(anyString(), anyString(), anyString()))
    .thenThrow(new RuntimeException("Service unavailable"));

        assertFalse(service.isValid(address));
    }
}
