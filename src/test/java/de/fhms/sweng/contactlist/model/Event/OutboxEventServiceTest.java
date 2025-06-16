package de.fhms.sweng.contactlist.model.Event;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import com.fasterxml.jackson.databind.ObjectMapper;

import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import de.fhms.sweng.contactlist.model.EventPublisher.Outbox.OutboxEvent;
import de.fhms.sweng.contactlist.model.EventPublisher.Outbox.OutboxEventService;
import de.fhms.sweng.contactlist.model.EventPublisher.PayloadInformationEvent;
import de.fhms.sweng.contactlist.outbound.Event.Outbox.OutboxRepository;

@ExtendWith(MockitoExtension.class)
class OutboxEventServiceTest {

    @InjectMocks
    private OutboxEventService outboxEventService;

    @Mock
    private ObjectMapper objectMapper;

    @Mock
    private OutboxRepository outboxRepository;

    @Captor
    private ArgumentCaptor<OutboxEvent> outboxEventCaptor;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void publish_shouldSaveEventSuccessfully() throws Exception {
        // Arrange
        int aggregateId = 123;
        EventType eventType = EventType.USER_CREATED;

        PayloadInformationEvent payload = new PayloadInformationEvent();
        String jsonPayload = "{\"some\":\"json\"}";

        when(objectMapper.writeValueAsString(payload)).thenReturn(jsonPayload);

        // Act
        outboxEventService.publish(aggregateId, eventType, payload);

        // Assert
        verify(outboxRepository, times(1)).save(outboxEventCaptor.capture());
        OutboxEvent savedEvent = outboxEventCaptor.getValue();

        assertEquals(eventType, savedEvent.getEventType());
        assertEquals(aggregateId, savedEvent.getAggregateId());
        assertEquals(jsonPayload, savedEvent.getPayload());
        assertNotNull(savedEvent.getCreatedAt());
    }

    @Test
    void publish_shouldSaveEventSuccessfully_withMockedPayload() throws Exception {
        // Arrange
        int aggregateId = 123;
        EventType eventType = EventType.USER_CREATED;

        PayloadInformationEvent payload = mock(PayloadInformationEvent.class);
        String jsonPayload = "{\"mocked\":\"payload\"}";

        when(objectMapper.writeValueAsString(payload)).thenReturn(jsonPayload);

        // Act
        outboxEventService.publish(aggregateId, eventType, payload);

        // Assert
        verify(outboxRepository).save(any(OutboxEvent.class));
    }

    @Test
    void publish_shouldStillSaveEvent_withZeroAggregateId() throws Exception {
        int aggregateId = 0;
        EventType eventType = EventType.USER_CREATED;
        PayloadInformationEvent payload = new PayloadInformationEvent(); // mit Settern

        String jsonPayload = "{}";
        when(objectMapper.writeValueAsString(payload)).thenReturn(jsonPayload);

        outboxEventService.publish(aggregateId, eventType, payload);

        verify(outboxRepository).save(outboxEventCaptor.capture());
        OutboxEvent event = outboxEventCaptor.getValue();

        assertEquals(0, event.getAggregateId());
    }

    @Test
    void publish_shouldCallRepositorySaveExactlyOnce() throws Exception {
        PayloadInformationEvent payload = new PayloadInformationEvent();
        when(objectMapper.writeValueAsString(payload)).thenReturn("{}");

        outboxEventService.publish(1, EventType.USER_CREATED, payload);

        verify(outboxRepository, times(1)).save(any(OutboxEvent.class));
    }


}
