package de.fhms.sweng.contactlist.model.Exception;

/**
 * Exception thrown when an error occurs during a call to an external API.
 * <p>
 * Used to wrap and signal runtime exceptions that happen while communicating with external services.
 * </p>
 */
public class ExternalApiRuntimeException extends RuntimeException {

    /**
     * Constructs a new ExternalApiRuntimeException with the specified detail message and cause.
     * @param message the detail message
     * @param cause the cause of the exception
     */
    public ExternalApiRuntimeException(String message, Throwable cause) {
        super(message, cause);
    }
}