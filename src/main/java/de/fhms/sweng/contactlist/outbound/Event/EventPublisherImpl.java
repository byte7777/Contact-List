package de.fhms.sweng.contactlist.outbound.Event;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;

import de.fhms.sweng.contactlist.model.EventPublisher.EventPublisher;
import de.fhms.sweng.contactlist.model.EventPublisher.PayloadInformationEvent;

/**
 * Implementation of {@link EventPublisher} that publishes events using Spring Cloud Stream.
 */
@Component
public class EventPublisherImpl implements EventPublisher {

    private final Logger LOGGER = LoggerFactory.getLogger(getClass());
    private StreamBridge streamBridge;

    /**
     * Constructor for EventPublisherImpl.
     *
     * @param streamBridge the StreamBridge used to send events
     */
    @Autowired
    public EventPublisherImpl(StreamBridge streamBridge) {
        this.streamBridge = streamBridge;
    }

    /**
     * Publishes a user registration event.
     *
     * @param event the {@link UserRegisterEvent} to publish
     * @return true if the event was published successfully, false otherwise
     */
    @Override
    public boolean publishEvent(PayloadInformationEvent event) {
        LOGGER.trace("Attempting to publish event: {}", event);
        var successfullyPublished = streamBridge.send("eventPublisher-out-0", event);
        if (successfullyPublished)
            LOGGER.trace("Event published: {}", event);
        else
            LOGGER.trace("Publishing event failed: {}", event);
        return successfullyPublished;
   }
}