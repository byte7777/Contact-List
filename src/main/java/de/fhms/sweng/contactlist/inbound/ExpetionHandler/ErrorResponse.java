package de.fhms.sweng.contactlist.inbound.ExpetionHandler;

import java.time.LocalDateTime;

/**
Data Transfer Object (DTO) for representing error responses in the API.
Contains the timestamp of the error, HTTP status code, and an error message.
Used to provide structured error information to API clients. 
*/
public class ErrorResponse {
    
    private LocalDateTime timestamp;
    private int status;
    private String message;

    public ErrorResponse(LocalDateTime timestamp, int status, String message) {
        this.timestamp = timestamp;
        this.status = status;
        this.message = message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
