package de.fhms.sweng.contactlist.model.Exception;

public class ExternalApiRuntimeException extends RuntimeException {

    public ExternalApiRuntimeException(String message, Throwable cause) {
        super(message, cause);
    }
}