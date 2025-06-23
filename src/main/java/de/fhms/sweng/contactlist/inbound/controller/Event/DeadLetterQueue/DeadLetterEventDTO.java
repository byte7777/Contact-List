package de.fhms.sweng.contactlist.inbound.controller.Event.DeadLetterQueue;

import java.time.Instant;

import de.fhms.sweng.contactlist.model.EventPublisher.EventType;

/**
 * Data Transfer Object (DTO) representing an event that has been placed in the dead letter queue.
 * <p>
 * Contains information about the failed event, including its type, payload, failure time, error message, and resolution status.
 * </p>
 */
public class DeadLetterEventDTO {

    /**
     * Unique identifier for the dead letter event.
     */
    private int id;

    /**
     * The type of aggregate (entity) associated with the event.
     */
    private String aggregateType;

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
     * Gets the unique identifier for the dead letter event.
     * @return the event ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the unique identifier for the dead letter event.
     * @param id the event ID
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Gets the type of aggregate associated with the event.
     * @return the aggregate type
     */
    public String getAggregateType() {
        return aggregateType;
    }

    /**
     * Sets the type of aggregate associated with the event.
     * @param aggregateType the aggregate type
     */
    public void setAggregateType(String aggregateType) {
        this.aggregateType = aggregateType;
    }

    /**
     * Gets the ID of the aggregate associated with the event.
     * @return the aggregate ID
     */
    public int getAggregateId() {
        return aggregateId;
    }

    /**
     * Sets the ID of the aggregate associated with the event.
     * @param aggregateId the aggregate ID
     */
    public void setAggregateId(int aggregateId) {
        this.aggregateId = aggregateId;
    }

    /**
     * Gets the type of the event that failed.
     * @return the event type
     */
    public EventType getEventType() {
        return eventType;
    }

    /**
     * Sets the type of the event that failed.
     * @param eventType the event type
     */
    public void setEventType(EventType eventType) {
        this.eventType = eventType;
    }

    /**
     * Gets the payload of the failed event.
     * @return the event payload
     */
    public String getPayload() {
        return payload;
    }

    /**
     * Sets the payload of the failed event.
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
     * Gets the error message describing why the event failed.
     * @return the error message
     */
    public String getErrorMessage() {
        return errorMessage;
    }

    /**
     * Sets the error message describing why the event failed.
     * @param errorMessage the error message
     */
    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    /**
     * Checks if the dead letter event has been resolved.
     * @return true if resolved, false otherwise
     */
    public boolean isResolved() {
        return resolved;
    }

    /**
     * Sets the resolution status of the dead letter event.
     * @param resolved true if resolved, false otherwise
     */
    public void setResolved(boolean resolved) {
        this.resolved = resolved;
    }
}