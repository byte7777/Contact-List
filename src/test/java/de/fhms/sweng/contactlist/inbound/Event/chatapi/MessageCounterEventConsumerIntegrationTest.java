package de.fhms.sweng.contactlist.inbound.Event.chatapi;

import java.util.function.Consumer;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import de.fhms.sweng.contactlist.inbound.externalApi.Consumer.MessageCounterEventDTO;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@SpringBootTest
public class MessageCounterEventConsumerIntegrationTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private Consumer<MessageCounterEventDTO> eventPublisher;

    private User testUser;

    @BeforeEach
    void setUp() {
        // Benutzer zum Test anlegen
        testUser = new User();
        testUser.setFirstname("testuser");
        testUser.setLastname("lastname");
        testUser.setEmail("test@example.com");
        testUser.setMessageCounter(0); // Initialwert

        testUser = userRepository.save(testUser);
    }

    @Test
    void testMessageCounterUpdateFromEvent() {
        // Given
        int newMessageCounter = 42;
        MessageCounterEventDTO event = new MessageCounterEventDTO(testUser.getId(), newMessageCounter);

        // When
        eventPublisher.accept(event);

        // Then
        User updatedUser = userRepository.findById(testUser.getId()).orElseThrow();
        assertThat(updatedUser.getMessageCounter()).isEqualTo(newMessageCounter);
    }
}
