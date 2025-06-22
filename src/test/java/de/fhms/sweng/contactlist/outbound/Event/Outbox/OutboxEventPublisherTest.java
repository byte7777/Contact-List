package de.fhms.sweng.contactlist.outbound.Event.Outbox;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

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
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue.DeadLetterEvent;
import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import de.fhms.sweng.contactlist.model.EventPublisher.Outbox.OutboxEvent;
import de.fhms.sweng.contactlist.outbound.Event.DeadLetterQueue.DeadLetterRepository;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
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

    @Captor
    private ArgumentCaptor<DeadLetterEvent> deadLetterCaptor;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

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

        verifyNoInteractions(deadLetterRepository);
    }

   /* @Test
    @Disabled //TODO
    void shouldRetryEventIfPublishingFailsButRetryCountBelowFive() {
        // Arrange
        OutboxEvent event = createOutboxEvent(UUID.randomUUID(), 2); // retryCount = 2
        when(outboxRepository.findPendingEvents()).thenReturn(List.of(event)); // Gibt Liste zurück!
        doThrow(new AmqpException("Temporary error")).when(rabbitTemplate)
            .convertAndSend(anyString(), anyString(), any(Object.class));      // Werft Exception IM LOOP

        // Act
        publisher.processOutboxEvents();

        // Assert: Retry count sollte inkrementiert worden sein
        assertEquals(3, event.getRetryCount(), "Retry count should be incremented by 1");
        assertNotNull(event.getLastTriedAt(), "LastTriedAt should be set");

        // Es darf nicht als published markiert werden und nicht im DeadLetter landen
        verify(outboxRepository, never()).markAsPublished(any());
        verify(deadLetterRepository, never()).save(any());
        // Optional: Prüfen, dass keine Löschung stattfindet
        verify(outboxRepository, never()).deleteById(any());
    }  */


   @Test
   @Disabled //TODO
    void shouldMoveToDeadLetterAfterFiveRetriesWithoutThrowing() {
        OutboxEvent event = new OutboxEvent();
        event.setId(UUID.randomUUID());
        event.setAggregateId(42);
        event.setEventType(EventType.USER_CREATED);
        event.setPayload("{\"test\":\"payload\"}");
        event.setRetryCount(4);   // WICHTIG!
        event.setCreatedAt(Instant.now());
        event.setPublished(false); // WICHTIG!


        when(outboxRepository.findPendingEvents()).thenReturn(List.of(event));
        doThrow(new AmqpException("Permanent error"))
                .when(rabbitTemplate).convertAndSend(anyString(), anyString(), any(Object.class));
        when(outboxRepository.findById(any())).thenReturn(Optional.of(event));


        publisher.processOutboxEvents();

        // Jetzt MUSS save aufgerufen worden sein!
        verify(deadLetterRepository).save(any(DeadLetterEvent.class)); // Für Captor:
        // verify(deadLetterRepository).save(deadLetterCaptor.capture());
        // DeadLetterEvent saved = deadLetterCaptor.getValue();
        verify(outboxRepository).deleteById(event.getId());
        verify(outboxRepository, never()).markAsPublished(any());

        assertEquals(5, event.getRetryCount());
        assertNotNull(event.getLastTriedAt());
    }



    @Test
    void shouldDoNothingWhenNoPendingEventsExist() {
        when(outboxRepository.findPendingEvents()).thenReturn(List.of());

        publisher.processOutboxEvents();

        verifyNoInteractions(rabbitTemplate, deadLetterRepository);
    }

    @Test
    void shouldNotProcessAlreadyPublishedEvents() {
    OutboxEvent publishedEvent = createOutboxEvent(UUID.randomUUID(), 0);
    publishedEvent.setPublished(true);

    when(outboxRepository.findPendingEvents()).thenReturn(List.of(publishedEvent));

    publisher.processOutboxEvents();

    verify(rabbitTemplate, never()).convertAndSend(anyString(), anyString(), any(Object.class));
    verify(outboxRepository, never()).markAsPublished(any());
    verifyNoInteractions(deadLetterRepository);
}

    @Test
    void shouldLogAndContinueIfOneEventFailsAndAnotherSucceeds() {

    OutboxEvent successEvent = createOutboxEvent(UUID.randomUUID(), 0);
    successEvent.setPayload("{\"success\":true}");
    OutboxEvent failEvent = createOutboxEvent(UUID.randomUUID(), 4);
    failEvent.setPayload("{\"fail\":true}");

    when(outboxRepository.findPendingEvents()).thenReturn(List.of(successEvent, failEvent));

   
    doNothing().when(rabbitTemplate).convertAndSend(
            eq("usermanger.events.exchange"), eq("USER_CREATED"), eq(successEvent.getPayload()));

    doThrow(new AmqpException("Rabbit is sad")).when(rabbitTemplate).convertAndSend(
            eq("usermanger.events.exchange"), eq("USER_CREATED"), eq(failEvent.getPayload()));

    publisher.processOutboxEvents();

   // verify(outboxRepository).markAsPublished(successEvent.getId());
   // verify(deadLetterRepository).save(any());
    verify(outboxRepository).deleteById(failEvent.getId());
    }



    @Test
    void shouldHandleMultipleRetriesAndDeadLetterEventsInSameRun() {
        OutboxEvent retryEvent = createOutboxEvent(UUID.randomUUID(), 2);
        retryEvent.setPayload("{\"retry\":true}");
        OutboxEvent deadEvent = createOutboxEvent(UUID.randomUUID(), 4);
        deadEvent.setPayload("{\"dead\":true}");

        when(outboxRepository.findPendingEvents()).thenReturn(List.of(retryEvent, deadEvent));

        doThrow(new AmqpException("Temporary")).when(rabbitTemplate)
            .convertAndSend(anyString(), anyString(), any(Object.class));

        publisher.processOutboxEvents();

        assertEquals(3, retryEvent.getRetryCount());
        assertNotNull(retryEvent.getLastTriedAt());

        verify(deadLetterRepository).save(any());
        verify(outboxRepository).deleteById(deadEvent.getId());
        verify(outboxRepository, never()).markAsPublished(any());
    }

   @Test
    void shouldMoveToDeadLetterQueueAfterFifthFailureWithoutThrowing() {
        // Arrange
        UUID eventId = UUID.randomUUID();
        OutboxEvent event = new OutboxEvent();
        event.setId(eventId);
        event.setAggregateId(42);
        event.setEventType(EventType.USER_CREATED);
        event.setPayload("{\"test\":\"payload\"}");
        event.setRetryCount(4); // 4 Fehlversuche -> nächster ist der 5.
        event.setCreatedAt(Instant.now());
        event.setPublished(false);

        when(outboxRepository.findPendingEvents()).thenReturn(List.of(event));
        doThrow(new AmqpException("Simulated RabbitMQ failure")).when(rabbitTemplate)
                .convertAndSend(anyString(), anyString(), any(Object.class));

        // Act
        publisher.processOutboxEvents();

        // Assert
        // Dead-letter wurde gespeichert
        verify(deadLetterRepository).save(deadLetterCaptor.capture());
        DeadLetterEvent deadLetter = deadLetterCaptor.getValue();

        assertEquals(42, deadLetter.getAggregateId());
        assertEquals(EventType.USER_CREATED, deadLetter.getEventType());
        assertEquals("{\"test\":\"payload\"}", deadLetter.getPayload());
        assertEquals("Simulated RabbitMQ failure", deadLetter.getErrorMessage());
        assertFalse(deadLetter.isResolved());
        assertNotNull(deadLetter.getFailedAt());

        // Event wurde gelöscht
        verify(outboxRepository).deleteById(eventId);

        // Kein publish-Marker
        verify(outboxRepository, never()).markAsPublished(any());

        // Retry-Status wurde erhöht
        assertEquals(5, event.getRetryCount());
        assertNotNull(event.getLastTriedAt());
    }


}
