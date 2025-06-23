package de.fhms.sweng.contactlist.model.Exception;

/**
 * Exception thrown when an attempt is made to add a user to a friend list,
 * but the user is already present in the friend list.
 * <p>
 * Used to signal duplicate friendship entries in the system.
 * </p>
 */
public class AlreadyInFriendListException extends RuntimeException {

    /**
     * Constructs a new AlreadyInFriendListException with the specified detail message.
     * @param exception the detail message
     */
    public AlreadyInFriendListException(String exception) {
        super(exception);
    }

}