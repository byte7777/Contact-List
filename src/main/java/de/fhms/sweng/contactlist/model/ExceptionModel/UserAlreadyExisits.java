package de.fhms.sweng.contactlist.model.ExceptionModel;

public class UserAlreadyExisits extends RuntimeException{

    public UserAlreadyExisits(String exception) {
        super(exception);
    }
}
