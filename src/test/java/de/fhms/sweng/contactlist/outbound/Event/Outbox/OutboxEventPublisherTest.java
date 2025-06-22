package de.fhms.sweng.contactlist.outbound.Event.Outbox;

import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue.DeadLetterEvent;
import de.fhms.sweng.contactlist.model.EventPublisher.Outbox.OutboxEvent;
import de.fhms.sweng.contactlist.outbound.Event.DeadLetterQueue.DeadLetterRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import java.time.Instant;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class OutboxEventPublisherTest {

    @Mock
    private OutboxRepository outboxRepository;

    @Mock
    private RabbitTemplate rabbitTemplate;

    @Mock
    private DeadLetterRepository deadLetterRepository;

    @InjectMocks
    private OutboxEventPublisher outboxEventPublisher;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    private OutboxEvent createEvent(long id, boolean published, int retryCount) {
        OutboxEvent event = mock(OutboxEvent.class);
        when(event.getId()).thenReturn((int) id);
        when(event.isPublished()).thenReturn(published);
        when(event.getRetryCount()).thenReturn(retryCount);
        when(event.getEventType()).thenReturn(EventType.USER_CREATED);
        when(event.getPayload()).thenReturn("{ \"test\": \"data\" }");
        when(event.getAggregateId()).thenReturn(123);
        return event;
    }

    @Test
    void testPublishEventSuccess() {
        OutboxEvent event = createEvent(1L, false, 0);
        when(outboxRepository.findPendingEvents()).thenReturn(List.of(event));

        outboxEventPublisher.processOutboxEvents();

        verify(rabbitTemplate).convertAndSend(eq("usermanger.events.exchange"), eq("USER_CREATED"), anyString());
        verify(outboxRepository).markAsPublished(1);
        verify(outboxRepository, never()).deleteById(anyInt());
        verify(deadLetterRepository, never()).save(any());
    }

    @Test
    void testSkipAlreadyPublishedEvent() {
        OutboxEvent event = createEvent(2L, true, 0);
        when(outboxRepository.findPendingEvents()).thenReturn(List.of(event));

        outboxEventPublisher.processOutboxEvents();

        verify(rabbitTemplate, never()).convertAndSend(anyString(), anyString(), anyString());
        verify(outboxRepository, never()).markAsPublished(anyInt());
    }

    @Test
    void testRetryEventLessThan5Tries() {
        OutboxEvent event = createEvent(3L, false, 3); // 3 retries so far
        when(outboxRepository.findPendingEvents()).thenReturn(List.of(event));
        doThrow(new AmqpException("fail!")).when(rabbitTemplate).convertAndSend(anyString(), anyString(), anyString());

        outboxEventPublisher.processOutboxEvents();

        verify(rabbitTemplate).convertAndSend(anyString(), anyString(), anyString());
        verify(event).setRetryCount(4);
        verify(event).setLastTriedAt(any(Instant.class));
        verify(outboxRepository, never()).deleteById(anyInt());
        verify(deadLetterRepository, never()).save(any());
    }

    @Test
    void testMoveToDeadLetterAfter5Retries() {
        OutboxEvent event = createEvent(4L, false, 4); // already 4 retries
        when(outboxRepository.findPendingEvents()).thenReturn(List.of(event));
        doThrow(new AmqpException("fail!")).when(rabbitTemplate).convertAndSend(anyString(), anyString(), anyString());

        outboxEventPublisher.processOutboxEvents();

        verify(rabbitTemplate).convertAndSend(anyString(), anyString(), anyString());
        verify(event).setRetryCount(5);
        verify(event).setLastTriedAt(any(Instant.class));
        verify(deadLetterRepository).save(any(DeadLetterEvent.class));
        verify(outboxRepository).deleteById(4);
    }

    private OutboxEvent createEvent(long id, boolean published, int retryCount, String payload) {
    OutboxEvent event = mock(OutboxEvent.class);
    when(event.getId()).thenReturn((int) id);
    when(event.isPublished()).thenReturn(published);
    when(event.getRetryCount()).thenReturn(retryCount);
    when(event.getEventType()).thenReturn(EventType.USER_CREATED);
    when(event.getPayload()).thenReturn(payload);
    when(event.getAggregateId()).thenReturn(123);
    return event;
    }

    @Test
    void testMultipleEventsProcessed() {
        // Drei verschiedene Payloads für gezieltes Mocking
        OutboxEvent event1 = createEvent(5L, false, 0, "payload1");
        OutboxEvent event2 = createEvent(6L, true, 0, "payload2"); // already published
        OutboxEvent event3 = createEvent(7L, false, 2, "payload3"); // wird failen

        when(outboxRepository.findPendingEvents()).thenReturn(List.of(event1, event2, event3));

        // event1: Erfolgreiches publish
        doNothing().when(rabbitTemplate).convertAndSend(
                eq("usermanger.events.exchange"),
                eq("USER_CREATED"),
                eq("payload1")
        );
        // event3: Wirft Exception => retry logic
        doThrow(new AmqpException("fail!")).when(rabbitTemplate).convertAndSend(
                eq("usermanger.events.exchange"),
                eq("USER_CREATED"),
                eq("payload3")
        );

        outboxEventPublisher.processOutboxEvents();

        // event1 erfolgreich veröffentlicht
        verify(rabbitTemplate).convertAndSend("usermanger.events.exchange", "USER_CREATED", "payload1");
        verify(outboxRepository).markAsPublished(5);

        // event2 (bereits published) wird übersprungen
        verify(rabbitTemplate, never()).convertAndSend("usermanger.events.exchange", "USER_CREATED", "payload2");
        verify(outboxRepository, never()).markAsPublished(6);

        // event3: Retry sollte aufgerufen werden
        verify(rabbitTemplate).convertAndSend("usermanger.events.exchange", "USER_CREATED", "payload3");
        verify(event3).setRetryCount(3); // retryCount war 2, wird auf 3 gesetzt
        verify(event3).setLastTriedAt(any(Instant.class));
        }


}
