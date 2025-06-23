package de.fhms.sweng.contactlist.model.Exception;

/**
 * Exception thrown when an attempt is made to create or add an entity that already exists.
 * <p>
 * Used to signal duplicate entries, such as when a user or resource with the same identifier already exists in the system.
 * </p>
 */
public class AlreadyExisitsException extends RuntimeException{

    /**
     * Constructs a new AlreadyExisitsException with the specified detail message.
     * @param exception the detail message
     */
    public AlreadyExisitsException(String exception) {
        super(exception);
    }
}