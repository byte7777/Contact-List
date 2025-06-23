package de.fhms.sweng.contactlist.model.EventPublisher.DeadLetterQueue;

import java.time.Instant;

import de.fhms.sweng.contactlist.model.EventPublisher.EventType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

/**
 * Entity representing an event that has been placed in the dead letter queue.
 * <p>
 * Stores information about failed events, including the event type, payload, failure time,
 * error message, and resolution status. Used for tracking and managing events that could not
 * be processed successfully, allowing for later inspection or reprocessing.
 * </p>
 *
 * <p>
 * Typical usage:
 * <pre>
 *     DeadLetterEvent event = new DeadLetterEvent();
 *     event.setAggregateId(123);
 *     event.setEventType(EventType.USER_CREATED);
 *     event.setPayload("{...}");
 *     event.setFailedAt(Instant.now());
 *     event.setErrorMessage("Database unavailable");
 *     event.setResolved(false);
 * </pre>
 * </p>
 *
 * @author michi
 * @since 1.0
 */
@Entity
@Table(name = "dead_letter_event")
@NoArgsConstructor
@AllArgsConstructor
public class DeadLetterEvent {

    /**
     * Unique identifier for the dead letter event.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    /**
     * The ID of the aggregate (entity) associated with the event.
     */
    private int aggregateId;

    /**
     * The type of the event that failed.
     */
    private EventType eventType;

    /**
     * The payload of the failed event, typically as a JSON string.
     */
    @Lob
    private String payload;

    /**
     * The timestamp when the event failed.
     */
    private Instant failedAt;

    /**
     * The error message describing why the event failed.
     */
    private String errorMessage;

    /**
     * Indicates whether the dead letter event has been resolved.
     */
    private boolean resolved;

    /**
     * Gets the unique identifier of the dead letter event.
     * @return the event ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the dead letter event.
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
     * Gets the timestamp when the event failed.
     * @return the failure timestamp
     */
    public Instant getFailedAt() {
        return failedAt;
    }

    /**
     * Sets the timestamp when the event failed.
     * @param failedAt the failure timestamp
     */
    public void setFailedAt(Instant failedAt) {
        this.failedAt = failedAt;
    }

    /**
     * Gets the error message associated with the failed event.
     * @return the error message
     */
    public String getErrorMessage() {
        return errorMessage;
    }

    /**
     * Sets the error message associated with the failed event.
     * @param errorMessage the error message
     */
    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    /**
     * Checks if the event has been resolved.
     * @return true if resolved, false otherwise
     */
    public boolean isResolved() {
        return resolved;
    }

    /**
     * Sets the resolution status of the event.
     * @param resolved true if resolved, false otherwise
     */
    public void setResolved(boolean resolved) {
        this.resolved = resolved;
    }
}