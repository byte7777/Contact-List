package de.fhms.sweng.contactlist.model.EventPublisher.Outbox;

import java.time.Instant;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import de.fhms.sweng.contactlist.model.EventPublisher.PayloadInformationEvent;
import de.fhms.sweng.contactlist.model.Exception.OutboxDeliveryException;
import de.fhms.sweng.contactlist.outbound.Event.Outbox.OutboxRepository;
import de.fhms.sweng.contactlist.outbound.Event.RequiredArgsConstructor;

/**
 * Service for publishing events to the outbox.
 * Handles serialization of event payloads and persists outbox events for reliable delivery.
 */
@Service
@RequiredArgsConstructor
public class OutboxEventService {

    private static final Logger LOGGER = LoggerFactory.getLogger(OutboxEventService.class);

    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private OutboxRepository outboxRepository;

    /**
     * Publishes an event to the outbox.
     * Serializes the payload, creates an OutboxEvent, and saves it to the repository.
     *
     * @param aggregateId the aggregate ID associated with the event
     * @param eventType the type of the event
     * @param payload the payload information for the event
     * @throws OutboxDeliveryException if serialization fails
     */
    public void publish(int aggregateId, EventType eventType, PayloadInformationEvent payload) {
        try {
            LOGGER.trace("Serializing payload for aggregateId: {}, eventType: {}", aggregateId, eventType);
            String jsonPayload = objectMapper.writeValueAsString(payload);

            OutboxEvent event = new OutboxEvent();
            event.setAggregateId(aggregateId);
            event.setEventType(eventType);
            event.setPayload(jsonPayload);
            event.setCreatedAt(Instant.now());

            LOGGER.debug("Saving OutboxEvent: {}", event);
            outboxRepository.save(event);
            LOGGER.info("OutboxEvent published successfully for aggregateId: {}, eventType: {}", aggregateId, eventType);

        } catch (JsonProcessingException e) {
            LOGGER.error("Error while parsing the payload for aggregateId: {}, eventType: {}", aggregateId, eventType, e);
            throw new OutboxDeliveryException("Error while parsing the payload", e);
        }
    }
}