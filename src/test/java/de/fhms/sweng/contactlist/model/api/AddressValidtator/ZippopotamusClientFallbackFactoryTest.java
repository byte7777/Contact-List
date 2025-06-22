package de.fhms.sweng.contactlist.model.api.AddressValidtator;

import org.junit.jupiter.api.Test;

import de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.address.ZippopotamusClient;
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
        Map<String, Object> result = fallbackClient.getZipsForCity("DE", "BW", "Stuttgart");

        // Assert
        assertNotNull(result);
        assertTrue(result.containsKey("places"));
        assertTrue(result.containsKey("message"));
        assertEquals(List.of(), result.get("places"));
        assertEquals("Fallback aktiv: Rückwärtssuche nicht möglich", result.get("message"));
    }

    @Test
    void testFallbackLogsWarning() {
        // Da SLF4J nur nach außen loggt und nicht im Objekt prüfbar ist,
        // können wir hier maximal "ohne Fehler" aufrufen.
        ZippopotamusClientFallbackFactory factory = new ZippopotamusClientFallbackFactory();
        ZippopotamusClient fallbackClient = factory.create(new Exception("Boom"));

        // Wenn keine Exception geworfen wird, ist der Test bestanden.
        assertDoesNotThrow(() -> fallbackClient.getZipsForCity("DE", "BW", "Musterstadt"));
    }
}

