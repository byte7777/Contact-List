package de.fhms.sweng.contactlist.inbound.ExpetionHandler;

import java.time.LocalDateTime;

/**
 * Data Transfer Object (DTO) for representing error responses in the API.
 * <p>
 * Contains the timestamp of the error, HTTP status code, and an error message.
 * Used to provide structured error information to API clients.
 * </p>
 */
public class ErrorResponse {
    
    /**
     * The timestamp when the error occurred.
     */
    private LocalDateTime timestamp;

    /**
     * The HTTP status code associated with the error.
     */
    private int status;

    /**
     * The error message describing the problem.
     */
    private String message;

    /**
     * Constructs an ErrorResponse with the given timestamp, status, and message.
     * @param timestamp the time the error occurred
     * @param status the HTTP status code
     * @param message the error message
     */
    public ErrorResponse(LocalDateTime timestamp, int status, String message) {
        this.timestamp = timestamp;
        this.status = status;
        this.message = message;
    }

    /**
     * Gets the timestamp when the error occurred.
     * @return the timestamp
     */
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    /**
     * Sets the timestamp when the error occurred.
     * @param timestamp the timestamp to set
     */
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    /**
     * Gets the HTTP status code associated with the error.
     * @return the status code
     */
    public int getStatus() {
        return status;
    }

    /**
     * Sets the HTTP status code associated with the error.
     * @param status the status code to set
     */
    public void setStatus(int status) {
        this.status = status;
    }

    /**
     * Gets the error message describing the problem.
     * @return the error message
     */
    public String getMessage() {
        return message;
    }

    /**
     * Sets the error message describing the problem.
     * @param message the error message to set
     */
    public void setMessage(String message) {
        this.message = message;
    }
}