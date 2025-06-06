package de.fhms.sweng.contactlist.outbound.Event.DeadLetterQ;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import de.fhms.sweng.contactlist.inbound.controller.Event.DeadLetterQueue.DeadLetterEventDTO;
import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue.DeadLetterEvent;
import de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue.DeadLetterService;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.outbound.Event.DeadLetterQueue.DeadLetterRepository;

@ExtendWith(MockitoExtension.class)
class DeadLetterServiceTest {

    @InjectMocks
    private DeadLetterService service; 

    @Mock
    private DeadLetterRepository deadLetterRepository;

    @Mock
    private RabbitTemplate rabbitTemplate;

    private final UUID testUUID = UUID.randomUUID();

    @Test
    void shouldReturnUnresolvedEvents() {
        DeadLetterEvent event = new DeadLetterEvent();
        event.setResolved(false);
        event.setAggregateId(1);
        event.setEventType(EventType.USER_CREATED);
        event.setPayload("{\"test\":true}");

        when(deadLetterRepository.findByResolvedFalse()).thenReturn(List.of(event));

        List<DeadLetterEventDTO> result = service.getUnresolvedEvents();

        assertEquals(1, result.size());
        assertEquals("USER_CREATED", result.get(0).getEventType());
    }

    @Test
    void shouldResendAndMarkAsResolved() {
        DeadLetterEvent event = new DeadLetterEvent();
        event.setId(123); // nicht UUID, sondern int!
        event.setEventType(EventType.USER_CREATED);
        event.setPayload("{\"resend\":true}");
        event.setResolved(false);

        when(deadLetterRepository.findById(testUUID)).thenReturn(Optional.of(event));

        service.resendEvent(testUUID);

        verify(rabbitTemplate).convertAndSend("usermanger.events.exchange", "USER_CREATED", event.getPayload());
        verify(deadLetterRepository).save(event);
        assertTrue(event.isResolved());
    }

    @Test
    void shouldThrowIfEventToResendNotFound() {
        when(deadLetterRepository.findById(testUUID)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> service.resendEvent(testUUID));
    }

    @Test
    void shouldThrowRuntimeExceptionIfResendFails() {
        DeadLetterEvent event = new DeadLetterEvent();
        event.setId(999);
        event.setEventType(EventType.USER_CREATED);
        event.setPayload("{\"fail\":true}");
        event.setResolved(false);

        when(deadLetterRepository.findById(testUUID)).thenReturn(Optional.of(event));
        doThrow(new AmqpException("Queue unreachable")).when(rabbitTemplate)
                .convertAndSend(anyString(), anyString(), any(Object.class));

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.resendEvent(testUUID));

        assertTrue(ex.getMessage().contains("Retry failed"));
        verify(deadLetterRepository, never()).save(any());
    }

    @Test
    void shouldDeleteDeadLetterEvent() {
        service.deleteEvent(testUUID);
        verify(deadLetterRepository).deleteById(testUUID);
    }

    @Test
    void shouldResendEvenIfEventWasAlreadyMarkedResolved() {
        DeadLetterEvent event = new DeadLetterEvent();
        event.setId(321);
        event.setEventType(EventType.USER_CREATED);
        event.setPayload("{\"already\":resolved}");
        event.setResolved(true); // <-- bereits als "resolved" markiert

        when(deadLetterRepository.findById(testUUID)).thenReturn(Optional.of(event));

        service.resendEvent(testUUID);

        verify(rabbitTemplate).convertAndSend("usermanger.events.exchange", EventType.USER_CREATED.toString(), event.getPayload());
        verify(deadLetterRepository).save(event);
        assertTrue(event.isResolved());
    }   

    @Test
    void shouldHandleResendWithEmptyPayload() {
        DeadLetterEvent event = new DeadLetterEvent();
        event.setId(777);
        event.setEventType(EventType.USER_CREATED);
        event.setPayload(""); // leerer Payload
        event.setResolved(false);

        when(deadLetterRepository.findById(testUUID)).thenReturn(Optional.of(event));

        service.resendEvent(testUUID);

        verify(rabbitTemplate).convertAndSend("usermanger.events.exchange", "USER_CREATED", "");
        verify(deadLetterRepository).save(event);
    }

    @Test
    void shouldConvertDeadLetterEntityToDtoCorrectly() {
        DeadLetterEvent event = new DeadLetterEvent();
        event.setId(1);
        event.setAggregateId(99);
        event.setEventType(EventType.USER_CREATED);
        event.setPayload("{\"hello\":\"world\"}");
        event.setFailedAt(Instant.now());
        event.setErrorMessage("oops");
        event.setResolved(false);

        when(deadLetterRepository.findByResolvedFalse()).thenReturn(List.of(event));

        List<DeadLetterEventDTO> result = service.getUnresolvedEvents();

        DeadLetterEventDTO dto = result.get(0);
        assertEquals(99, dto.getAggregateId());
        assertEquals(EventType.USER_CREATED, dto.getEventType());
        assertEquals("{\"hello\":\"world\"}", dto.getPayload());
        assertEquals("oops", dto.getErrorMessage());
        assertFalse(dto.isResolved());
    }


}

