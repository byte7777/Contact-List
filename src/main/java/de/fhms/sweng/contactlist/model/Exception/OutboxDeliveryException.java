package de.fhms.sweng.contactlist.model.Exception;

public class OutboxDeliveryException extends RuntimeException {
    public OutboxDeliveryException(String message, Throwable cause) {
        super(message, cause);
    }
}
