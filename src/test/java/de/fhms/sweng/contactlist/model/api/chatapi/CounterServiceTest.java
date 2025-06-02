package de.fhms.sweng.contactlist.model.api.chatapi;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Optional;

import de.fhms.sweng.contactlist.inbound.externalApi.Consumer.MessageCounterEventDTO;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.ChatApi.CounterService;
import de.fhms.sweng.contactlist.outbound.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

class CounterServiceTest {

    @Mock
    private UserRepository userRepository;
    @InjectMocks
    private CounterService counterService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }
    
    @Test
    void testProcess_SuccessfulUpdate() {
        // Arrange
        MessageCounterEventDTO event = new MessageCounterEventDTO();
        event.setId(1);
        event.setMessageCounter(42);

        User mockUser = new User();
        mockUser.setId(1);
        mockUser.setMessageCounter(0);

        when(userRepository.findById(1)).thenReturn(Optional.of(mockUser));

        // Act
        counterService.process(event);

        // Assert
        assertEquals(42, mockUser.getMessageCounter());
        verify(userRepository).save(mockUser);
    }

    @Test
    void testProcess_UserNotFound_ThrowsException() {
        // Arrange
        MessageCounterEventDTO event = new MessageCounterEventDTO();
        event.setId(999);
        event.setMessageCounter(100);

        when(userRepository.findById(999)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(NotFoundException.class, () -> counterService.process(event));
        verify(userRepository, never()).save(any());
    }
}
