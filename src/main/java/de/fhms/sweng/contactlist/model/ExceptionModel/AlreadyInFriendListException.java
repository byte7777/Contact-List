package de.fhms.sweng.contactlist.model.ExceptionModel;

public class AlreadyInFriendListException extends RuntimeException {

    public AlreadyInFriendListException(String exception) {
        super(exception);
    }

}
