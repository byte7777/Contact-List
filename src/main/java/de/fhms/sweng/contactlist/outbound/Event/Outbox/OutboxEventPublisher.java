package de.fhms.sweng.contactlist.outbound.Event.Outbox;

import java.time.Instant;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue.DeadLetterEvent;
import de.fhms.sweng.contactlist.model.EventPublisher.Outbox.OutboxEvent;
import de.fhms.sweng.contactlist.model.Exception.OutboxDeliveryException;
import de.fhms.sweng.contactlist.outbound.Event.DeadLetterQueue.DeadLetterRepository;
import lombok.RequiredArgsConstructor;

/**
 * Publishes outbox events to RabbitMQ and manages their delivery status.
 * Periodically checks for pending events and attempts to deliver them.
 * If delivery fails, retries up to 5 times before throwing an exception.
 */
@Component
@RequiredArgsConstructor
public class OutboxEventPublisher {

    private static final Logger logger = LoggerFactory.getLogger(OutboxEventPublisher.class);
    
    @Autowired
    private final OutboxRepository outboxRepository;
    @Autowired
    private final RabbitTemplate rabbitTemplate;
    @Autowired
    private final DeadLetterRepository deadLetterRepository;

    /**
     * Processes pending outbox events and publishes them to RabbitMQ.
     * Retries failed events up to 5 times before marking them as failed.
     * Scheduled to run every minute.
     */
    @Scheduled(fixedDelay = 60000) // every 1 minute //TODO anpassen!!!
    @Transactional
    public void processOutboxEvents() {
        logger.trace("Starting processing of outbox events.");
        List<OutboxEvent> events = outboxRepository.findPendingEvents();

        for (OutboxEvent event : events) {
            if (event.isPublished()) {
            logger.warn("Skipping already published event: {}", event.getId());
            continue;
            }
            try {
                logger.debug("Publishing event with ID {} and type {}", event.getId(), event.getEventType());
                rabbitTemplate.convertAndSend("usermanger.events.exchange", event.getEventType().toString(), event.getPayload());
                outboxRepository.markAsPublished(event.getId());
                logger.info("Successfully published event with ID {}", event.getId());
           
            } catch (AmqpException e) {
                int retries = event.getRetryCount() + 1;
                event.setRetryCount(retries);
                event.setLastTriedAt(Instant.now());
                logger.warn("Failed to publish event with ID {} (attempt {}): {}", event.getId(), retries, e.getMessage());

                if (retries >= 5) { 
                    //after 5 retries the event will be put into the dead letter queue

                    logger.error("Event {} failed after 5 retries.", event.getId());
                    DeadLetterEvent deadLetter = new DeadLetterEvent();
                    deadLetter.setAggregateId(event.getAggregateId());
                    deadLetter.setEventType(event.getEventType().toString());
                    deadLetter.setPayload(event.getPayload());
                    deadLetter.setFailedAt(Instant.now());
                    deadLetter.setErrorMessage(e.getMessage());
                    deadLetter.setResolved(false);

                deadLetterRepository.save(deadLetter);
                outboxRepository.deleteById(event.getId());

                //TODO ?? --> wenn er ne exp wirft, dann bricht ja der Loop ab und es geht nicht weiter !!
                //throw new OutboxDeliveryException("Event " + event.getId() + " failed after 5 retries.", e);
                logger.error("Event {} failed after 5 retries and moved to DLQ", event.getId());
                continue;
                }
            }
        }
        logger.info("Finished processing outbox events.");
    }
}