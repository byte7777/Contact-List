package de.fhms.sweng.contactlist.model.EventPublisher.Outbox;

import java.time.Instant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import de.fhms.sweng.contactlist.model.EventPublisher.PayloadInformationEvent;
import de.fhms.sweng.contactlist.model.Exception.OutboxDeliveryException;
import de.fhms.sweng.contactlist.outbound.Event.Outbox.OutboxRepository;
import de.fhms.sweng.contactlist.outbound.Event.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OutboxEventService {
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private OutboxRepository outboxRepository;
    
   public void publish(int aggregateId, EventType eventType, PayloadInformationEvent payload) {
        try {

            String jsonPayload = objectMapper.writeValueAsString(payload);

            OutboxEvent event = new OutboxEvent();

            //add information 
            event.setAggregateId(aggregateId); //id
            event.setEventType(eventType); //enum type
            event.setPayload(jsonPayload); //payload of the information
            event.setCreatedAt(Instant.now()); //time 
           
            outboxRepository.save(event);

        } catch (JsonProcessingException e) {
            throw new OutboxDeliveryException("Error while prasing the payload", e);
        }
    }
    
}
