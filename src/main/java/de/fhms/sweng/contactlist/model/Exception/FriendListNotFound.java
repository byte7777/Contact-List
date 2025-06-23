package de.fhms.sweng.contactlist.model.Exception;

/**
 * Exception thrown when a friend list cannot be found in the system.
 * <p>
 * Used to signal that the requested friend list does not exist, for example when querying by ID.
 * </p>
 */
public class FriendListNotFound extends RuntimeException {

    /**
     * Constructs a new FriendListNotFound exception with the specified detail message.
     * @param exception the detail message
     */
    public FriendListNotFound(String exception) {
        super(exception);
    }
}