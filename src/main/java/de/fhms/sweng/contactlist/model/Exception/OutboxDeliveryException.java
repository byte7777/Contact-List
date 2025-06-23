package de.fhms.sweng.contactlist.model.Exception;

/**
 * Exception thrown when the delivery of an outbox event fails.
 * <p>
 * Used to signal errors that occur during the process of delivering or publishing events
 * from the outbox, such as network failures or serialization issues.
 * </p>
 */
public class OutboxDeliveryException extends RuntimeException {

    /**
     * Constructs a new OutboxDeliveryException with the specified detail message and cause.
     * @param message the detail message
     * @param cause the cause of the exception
     */
    public OutboxDeliveryException(String message, Throwable cause) {
        super(message, cause);
    }
}