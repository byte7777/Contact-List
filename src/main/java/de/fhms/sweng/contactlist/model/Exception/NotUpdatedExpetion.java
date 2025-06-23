package de.fhms.sweng.contactlist.model.Exception;

/**
 * Exception thrown when an update operation fails or does not result in any changes.
 * <p>
 * Used to signal that an attempted update did not succeed, for example due to validation errors
 * or because the entity was not found or unchanged.
 * </p>
 */
public class NotUpdatedExpetion extends RuntimeException {

    /**
     * Constructs a new NotUpdatedExpetion with the specified detail message.
     * @param exception the detail message
     */
    public NotUpdatedExpetion(String exception) {
        super(exception);
    }

}