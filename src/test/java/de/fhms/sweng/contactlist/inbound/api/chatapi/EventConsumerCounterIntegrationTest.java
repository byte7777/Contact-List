package de.fhms.sweng.contactlist.inbound.api.chatapi;

import de.fhms.sweng.contactlist.inbound.externalApi.Consumer.EventConsumerCounter;
import de.fhms.sweng.contactlist.inbound.externalApi.Consumer.MessageCounterEventDTO;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.ChatApi.CounterService;
import de.fhms.sweng.contactlist.outbound.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@ActiveProfiles("test")
@SpringBootTest
class EventConsumerCounterIntegrationTest {

    @Autowired
    private EventConsumerCounter eventConsumer;

    @Autowired
    private CounterService counterService;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll(); // Testdaten bereinigen
    }

    @Test
    void testAccept_updatesMessageCounterSuccessfully() {
        // Arrange
        User user = new User();
        user.setMessageCounter(0);
        User savedUser = userRepository.save(user);

        MessageCounterEventDTO event = new MessageCounterEventDTO();
        event.setId(savedUser.getId());
        event.setMessageCounter(42);

        // Act
        eventConsumer.accept(event);

        // Assert
        User updatedUser = userRepository.findById(savedUser.getId()).orElseThrow();
        assertEquals(42, updatedUser.getMessageCounter());
    }

    @Test
    void testAccept_userNotFound_throwsNotFoundException() {
        // Arrange
        MessageCounterEventDTO event = new MessageCounterEventDTO();
        event.setId(9999); // absichtlich nicht vorhanden
        event.setMessageCounter(123);

        // Act & Assert
        assertThrows(NotFoundException.class, () -> eventConsumer.accept(event));
    }
}