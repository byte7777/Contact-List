package de.fhms.sweng.contactlist.model.EventPublisher;

/**
 * Interface for publishing user registration events.
 */
public interface EventPublisher {

    public boolean publishEvent(PayloadInformationEvent event);

}