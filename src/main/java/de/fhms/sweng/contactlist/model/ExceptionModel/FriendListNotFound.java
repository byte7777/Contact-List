package de.fhms.sweng.contactlist.model.ExceptionModel;

public class FriendListNotFound extends RuntimeException {
    public FriendListNotFound(String exception) {
        super(exception);
    }
}
