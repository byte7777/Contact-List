package de.fhms.sweng.contactlist.inbound.controller.Event.DeadLetterQueue;

import java.time.Instant;

import de.fhms.sweng.contactlist.model.EventPublisher.EventType;

/**
 * Data Transfer Object (DTO) representing an event that has been placed in the dead letter queue.
 * Contains information about the failed event, including its type, payload, failure time, error message, and resolution status.
 */
public class DeadLetterEventDTO {

    private int id;
    private String aggregateType;
    private int aggregateId;
    private EventType eventType;
    private String payload;
    private Instant failedAt;
    private String errorMessage;
    private boolean resolved;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAggregateType() {
        return aggregateType;
    }

    public void setAggregateType(String aggregateType) {
        this.aggregateType = aggregateType;
    }

    public int getAggregateId() {
        return aggregateId;
    }

    public void setAggregateId(int aggregateId) {
        this.aggregateId = aggregateId;
    }

    public EventType getEventType() {
        return eventType;
    }

    public void setEventType(EventType eventType) {
        this.eventType = eventType;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }

    public Instant getFailedAt() {
        return failedAt;
    }

    public void setFailedAt(Instant failedAt) {
        this.failedAt = failedAt;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public boolean isResolved() {
        return resolved;
    }

    public void setResolved(boolean resolved) {
        this.resolved = resolved;
    }
}