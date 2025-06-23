package de.fhms.sweng.contactlist.model.EventPublisher.Outbox;

import java.time.Instant;

import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

/**
 * Entity representing an outbox event for reliable event publishing.
 * <p>
 * Stores event data to be published, including event type, payload, creation time,
 * publication status, retry count, and last tried timestamp.
 * Used for implementing the Outbox pattern to ensure reliable event delivery.
 * </p>
 *
 * <p>
 * Typical usage:
 * <pre>
 *     OutboxEvent event = new OutboxEvent();
 *     event.setAggregateId(123);
 *     event.setEventType(EventType.USER_CREATED);
 *     event.setPayload("{...}");
 *     event.setCreatedAt(Instant.now());
 *     event.setPublished(false);
 *     event.setRetryCount(0);
 *     event.setLastTriedAt(null);
 * </pre>
 * </p>
 *
 * <p>
 * The Outbox pattern is used to reliably publish events by first storing them in the database,
 * then processing and publishing them asynchronously. This ensures that events are not lost
 * even if the publishing process fails, as they can be retried based on the retry count.
 * </p>
 *
 * @author michi
 * @since 1.0
 */
@Entity
@Table(name = "outbox_event")
public class OutboxEvent {

    /**
     * Unique identifier for the outbox event.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    /**
     * The ID of the aggregate (entity) associated with the event.
     */
    private int aggregateId;  

    /**
     * The type of the event to be published.
     */
    @Enumerated(EnumType.STRING)
    private EventType eventType;

    /**
     * The payload of the event, typically as a JSON string.
     */
    @Lob
    private String payload;   

    /**
     * The timestamp when the event was created.
     */
    private Instant createdAt;

    /**
     * Indicates whether the event has been published.
     */
    private boolean published = false;

    /**
     * The number of times publishing the event has been retried.
     */
    private int retryCount;

    /**
     * The timestamp of the last attempt to publish the event.
     */
    private Instant lastTriedAt;

    /**
     * Gets the unique identifier of the outbox event.
     * @return the event ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the outbox event.
     * @param id the event ID
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Gets the aggregate ID associated with the event.
     * @return the aggregate ID
     */
    public int getAggregateId() {
        return aggregateId;
    }

    /**
     * Sets the aggregate ID associated with the event.
     * @param aggregateId the aggregate ID
     */
    public void setAggregateId(int aggregateId) {
        this.aggregateId = aggregateId;
    }

    /**
     * Gets the type of the event.
     * @return the event type
     */
    public EventType getEventType() {
        return eventType;
    }

    /**
     * Sets the type of the event.
     * @param eventType the event type
     */
    public void setEventType(EventType eventType) {
        this.eventType = eventType;
    }

    /**
     * Gets the payload of the event.
     * @return the event payload
     */
    public String getPayload() {
        return payload;
    }

    /**
     * Sets the payload of the event.
     * @param payload the event payload
     */
    public void setPayload(String payload) {
        this.payload = payload;
    }

    /**
     * Gets the creation timestamp of the event.
     * @return the creation time
     */
    public Instant getCreatedAt() {
        return createdAt;
    }

    /**
     * Sets the creation timestamp of the event.
     * @param createdAt the creation time
     */
    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    /**
     * Checks if the event has been published.
     * @return true if published, false otherwise
     */
    public boolean isPublished() {
        return published;
    }

    /**
     * Sets the publication status of the event.
     * @param published true if published, false otherwise
     */
    public void setPublished(boolean published) {
        this.published = published;
    }

    /**
     * Gets the retry count for publishing the event.
     * @return the retry count
     */
    public int getRetryCount() {
        return retryCount;
    }

    /**
     * Sets the retry count for publishing the event.
     * @param retryCount the retry count
     */
    public void setRetryCount(int retryCount) {
        this.retryCount = retryCount;
    }

    /**
     * Gets the timestamp of the last attempt to publish the event.
     * @return the last tried timestamp
     */
    public Instant getLastTriedAt() {
        return lastTriedAt;
    }

    /**
     * Sets the timestamp of the last attempt to publish the event.
     * @param lastTriedAt the last tried timestamp
     */
    public void setLastTriedAt(Instant lastTriedAt) {
        this.lastTriedAt = lastTriedAt;
    }

    /**
     * Default constructor initializing default values.
     */
    public OutboxEvent() {
        this.published = false;
        this.retryCount = 0;
        this.lastTriedAt = null;
    }
}