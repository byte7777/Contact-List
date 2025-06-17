package de.fhms.sweng.contactlist.model.Event;

import java.util.Optional;
import java.util.function.Consumer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import de.fhms.sweng.contactlist.inbound.externalApi.Consumer.MessageCounterEventDTO;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.EventConsumer.ChatApi.MessageCounterEventConsumer;
import de.fhms.sweng.contactlist.outbound.UserRepository;

class MessageCounterEventConsumerTest {

    private UserRepository userRepository;
    private MessageCounterEventConsumer consumerClass;
    private Consumer<MessageCounterEventDTO> consumer;

    @BeforeEach
    void setUp() {
        userRepository = mock(UserRepository.class);
        consumerClass = new MessageCounterEventConsumer(userRepository);
        consumer = consumerClass.eventPublisher();
    }

    @Test
    void shouldUpdateMessageCounterWhenUserExists() {
        // Arrange
        User mockUser = new User();
        mockUser.setId(1);
        mockUser.setMessageCounter(0);

        when(userRepository.findById(1)).thenReturn(Optional.of(mockUser));
        when(userRepository.save(mockUser)).thenReturn(mockUser);

        MessageCounterEventDTO event = new MessageCounterEventDTO(1, 42);

        // Act
        consumer.accept(event);

        // Assert
        assertEquals(42, mockUser.getMessageCounter());
        verify(userRepository).save(mockUser);
    }

    @Test
    void shouldThrowNotFoundExceptionWhenUserDoesNotExist() {
        // Arrange
        when(userRepository.findById(99)).thenReturn(Optional.empty());
        MessageCounterEventDTO event = new MessageCounterEventDTO(99, 5);

        // Act + Assert
        assertThrows(NotFoundException.class, () -> consumer.accept(event));
        verify(userRepository, never()).save(any());
    }
}
