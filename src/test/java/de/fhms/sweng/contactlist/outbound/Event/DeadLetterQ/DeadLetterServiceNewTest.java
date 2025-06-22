package de.fhms.sweng.contactlist.outbound.Event.DeadLetterQ;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

import java.time.Instant;
import java.util.List;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue.DeadLetterEvent;
import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import de.fhms.sweng.contactlist.model.EventPublisher.Outbox.OutboxEvent;
import de.fhms.sweng.contactlist.outbound.Event.DeadLetterQueue.DeadLetterRepository;
import de.fhms.sweng.contactlist.outbound.Event.Outbox.OutboxEventPublisher;
import de.fhms.sweng.contactlist.outbound.Event.Outbox.OutboxRepository;

@SpringBootTest
@Disabled // Entfernen, wenn du laufen lassen willst
class OutboxEventPublisherTest {

    @Autowired
    private OutboxEventPublisher publisher;

    @Mock
    private OutboxRepository outboxRepository;
    @Mock
    private RabbitTemplate rabbitTemplate;
    @Mock
    private DeadLetterRepository deadLetterRepository;

    private OutboxEvent createOutboxEvent(int id, int retryCount) {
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
        int eventId = 1;
        OutboxEvent event = createOutboxEvent(eventId, 0);
        when(outboxRepository.findPendingEvents()).thenReturn(List.of(event));

        doNothing().when(rabbitTemplate).convertAndSend(anyString(), anyString(), any(String.class));

        publisher.processOutboxEvents();

        verify(rabbitTemplate).convertAndSend(
            eq("usermanger.events.exchange"),
            eq("USER_CREATED"),
            eq(event.getPayload())
        );
        verify(outboxRepository).markAsPublished(eventId);
        verifyNoInteractions(deadLetterRepository);
        verify(outboxRepository, never()).deleteById(anyInt());
    }

    @Test
    void shouldRetryEventIfPublishingFailsButRetryCountBelowFive() {
        int eventId = 2;
        OutboxEvent event = createOutboxEvent(eventId, 2);
        when(outboxRepository.findPendingEvents()).thenReturn(List.of(event));
        doThrow(new AmqpException("Temporary error"))
            .when(rabbitTemplate).convertAndSend(anyString(), anyString(), any(String.class));

        publisher.processOutboxEvents();

        assertEquals(3, event.getRetryCount(), "Retry count should be incremented by 1");
        assertNotNull(event.getLastTriedAt(), "LastTriedAt should be set");

        verify(outboxRepository, never()).markAsPublished(anyInt());
        verify(deadLetterRepository, never()).save(any());
        verify(outboxRepository, never()).deleteById(anyInt());
    }

    @Test
    void shouldMoveToDeadLetterAfterFiveRetriesWithoutThrowing() {
        int eventId = 3;
        OutboxEvent event = createOutboxEvent(eventId, 4); // Vor dem 5. Versuch
        event.setAggregateId(42);
        event.setEventType(EventType.USER_CREATED);
        event.setPayload("{\"test\":\"payload\"}");
        event.setCreatedAt(Instant.now());
        event.setPublished(false);

        when(outboxRepository.findPendingEvents()).thenReturn(List.of(event));
        doThrow(new AmqpException("Permanent error"))
            .when(rabbitTemplate).convertAndSend(anyString(), anyString(), any(String.class));

        publisher.processOutboxEvents();

        verify(deadLetterRepository).save(any(DeadLetterEvent.class));
        verify(outboxRepository).deleteById(eventId);
        verify(outboxRepository, never()).markAsPublished(anyInt());

        assertEquals(5, event.getRetryCount());
        assertNotNull(event.getLastTriedAt());
    }
}
