package de.fhms.sweng.contactlist.model.ExceptionModel;

public class NotFoundException extends RuntimeException {
   
    public NotFoundException(String exception) {
        super(exception);
    }

}
