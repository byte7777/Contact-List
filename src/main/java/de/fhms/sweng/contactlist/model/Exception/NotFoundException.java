package de.fhms.sweng.contactlist.model.Exception;

/**
 * Exception thrown when a requested entity or resource cannot be found in the system.
 * <p>
 * Used to signal that the requested object does not exist, for example when querying by ID or unique attribute.
 * </p>
 */
public class NotFoundException extends RuntimeException {
   
    /**
     * Constructs a new NotFoundException with the specified detail message.
     * @param exception the detail message
     */
    public NotFoundException(String exception) {
        super(exception);
    }

}