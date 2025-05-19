package de.fhms.sweng.contactlist.model.EventPublisher.Outbox;

import java.util.UUID;

import java.time.Instant;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

// import ch.qos.logback.core.spi.ConfigurationEvent.EventType;
import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import de.fhms.sweng.contactlist.model.EventPublisher.PayloadInformationEvent;
import de.fhms.sweng.contactlist.model.Exception.OutboxDeliveryException;
import de.fhms.sweng.contactlist.outbound.Event.RequiredArgsConstructor;
import de.fhms.sweng.contactlist.outbound.Event.Outbox.OutboxRepository;

@Service
@RequiredArgsConstructor
public class OutboxEventService {

    private ObjectMapper objectMapper;
    private OutboxRepository outboxRepository;
   public void publish(String aggregateType, int aggregateId, EventType eventType, PayloadInformationEvent payload) {
        try {
            String jsonPayload = objectMapper.writeValueAsString(payload);

            OutboxEvent event = new OutboxEvent();
            event.setEventType(eventType);
            event.setAggregateId(aggregateId);
            event.setAggregateType(aggregateType);
            event.setPayload(jsonPayload);
            event.setCreatedAt(Instant.now());
            /*
         * UUID.randomUUID(),
            "User",
            String.valueOf(user.getId()),
            "UserCreated",
            payload,
            Instant.now()
         */
            outboxRepository.save(event);

        } catch (JsonProcessingException e) {
            throw new OutboxDeliveryException("Error while prasing the payload", e);
        }
    }
    }
