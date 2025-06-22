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
 * Stores information about failed events, including the event type, payload, failure time,
 * error message, and resolution status.
 */
@Entity
@Table(name = "dead_letter_event")
@NoArgsConstructor
@AllArgsConstructor
public class DeadLetterEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int aggregateId;
    private EventType eventType;

    @Lob
    private String payload;

    private Instant failedAt;
    private String errorMessage;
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