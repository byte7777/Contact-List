package de.fhms.sweng.contactlist.model.EventPublisher;

import java.util.Map;

/**
 * Class for publishing user registration events.
 */
public record UserRegisterEvent(

Long id, Map<String, 
Object> newFields

) {}