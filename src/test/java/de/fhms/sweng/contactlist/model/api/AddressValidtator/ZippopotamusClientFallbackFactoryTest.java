package de.fhms.sweng.contactlist.model.api.AddressValidtator;

import org.junit.jupiter.api.Test;

import de.fhms.sweng.contactlist.outbound.externAPI.address.ZippopotamusClient;
import de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.address.ZippopotamusClientFallbackFactory;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Map;

class ZippopotamusClientFallbackFactoryTest {

    @Test
    void testFallbackReturnsEmptyPlacesAndMessage() {
        // Arrange
        ZippopotamusClientFallbackFactory factory = new ZippopotamusClientFallbackFactory();
        Throwable cause = new RuntimeException("Testfehler");

        ZippopotamusClient fallbackClient = factory.create(cause);

        // Act
        Map<String, Object> result = fallbackClient.getZipsForPostcode("DE", "70173");

        // Assert
        assertNotNull(result);
        assertTrue(result.containsKey("places"));
        assertTrue(result.containsKey("message"));
        assertEquals(List.of(), result.get("places"));
        assertEquals("Fallback aktiv: Rückwärtssuche nicht möglich", result.get("message"));
    }

    @Test
    void testFallbackLogsWarning() {
        // Logging kann nicht geprüft werden – aber es soll kein Fehler geworfen werden
        ZippopotamusClientFallbackFactory factory = new ZippopotamusClientFallbackFactory();
        ZippopotamusClient fallbackClient = factory.create(new Exception("Boom"));

        // Sollte einfach durchlaufen
        assertDoesNotThrow(() -> fallbackClient.getZipsForPostcode("DE", "99999"));
    }
}
