package de.fhms.sweng.contactlist.outbound.Event.DeadLetterQ;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue.DeadLetterEvent;
import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import de.fhms.sweng.contactlist.model.EventPublisher.Outbox.OutboxEvent;
import de.fhms.sweng.contactlist.outbound.Event.DeadLetterQueue.DeadLetterRepository;
import de.fhms.sweng.contactlist.outbound.Event.Outbox.OutboxEventPublisher;
import de.fhms.sweng.contactlist.outbound.Event.Outbox.OutboxRepository;

@SpringBootTest
 @Disabled
class OutboxEventPublisherTest {

    @Autowired
    private OutboxEventPublisher publisher;

    @Mock
    private OutboxRepository outboxRepository;
    @Mock
    private RabbitTemplate rabbitTemplate;
    @Mock
    private DeadLetterRepository deadLetterRepository;

    private OutboxEvent createOutboxEvent(UUID id, int retryCount) {
        OutboxEvent event = new OutboxEvent();
        event.setId(id);
        event.setAggregateId(101);
        event.setEventType(EventType.USER_CREATED);
        event.setPayload("{\"data\":\"test\"}");
        event.setRetryCount(retryCount);
        event.setPublished(false);
        event.setCreatedAt(Instant.now());
        return event;
    }

    @Test
    @Disabled
    void shouldPublishSuccessfullyAndMarkAsPublished() {
        UUID eventId = UUID.randomUUID();
        OutboxEvent event = createOutboxEvent(eventId, 0);
        when(outboxRepository.findPendingEvents()).thenReturn(List.of(event));

        publisher.processOutboxEvents();

        // Verify: Sollte published werden, keine DeadLetter, kein Delete
        verify(rabbitTemplate).convertAndSend(
            eq("usermanger.events.exchange"),
            eq("USER_CREATED"),
            eq(event.getPayload())
        );
        verify(outboxRepository).markAsPublished(eventId);
        verifyNoInteractions(deadLetterRepository);
        verify(outboxRepository, never()).deleteById(any());
    }

    @Test
    void shouldRetryEventIfPublishingFailsButRetryCountBelowFive() {
        OutboxEvent event = createOutboxEvent(UUID.randomUUID(), 2);
        when(outboxRepository.findPendingEvents()).thenReturn(List.of(event));
        doThrow(new AmqpException("Temporary error"))
            .when(rabbitTemplate).convertAndSend(anyString(), anyString(), any(String.class));

        publisher.processOutboxEvents();

        assertEquals(3, event.getRetryCount(), "Retry count should be incremented by 1");
        assertNotNull(event.getLastTriedAt(), "LastTriedAt should be set");

        verify(outboxRepository, never()).markAsPublished(any());
        verify(deadLetterRepository, never()).save(any());
        verify(outboxRepository, never()).deleteById(any());
    }

    @Test
    void shouldMoveToDeadLetterAfterFiveRetriesWithoutThrowing() {
        OutboxEvent event = new OutboxEvent();
        event.setId(UUID.randomUUID());
        event.setAggregateId(42);
        event.setEventType(EventType.USER_CREATED);
        event.setPayload("{\"test\":\"payload\"}");
        event.setRetryCount(4);
        event.setCreatedAt(Instant.now());
        event.setPublished(false);

        when(outboxRepository.findPendingEvents()).thenReturn(List.of(event));
        doThrow(new AmqpException("Permanent error"))
            .when(rabbitTemplate).convertAndSend(anyString(), anyString(), any(String.class));

        publisher.processOutboxEvents();

        verify(deadLetterRepository).save(any(DeadLetterEvent.class));
        verify(outboxRepository).deleteById(event.getId());
        verify(outboxRepository, never()).markAsPublished(any());

        assertEquals(5, event.getRetryCount());
        assertNotNull(event.getLastTriedAt());
    }
}
