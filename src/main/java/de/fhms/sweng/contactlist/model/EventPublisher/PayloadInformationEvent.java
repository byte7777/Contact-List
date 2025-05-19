package de.fhms.sweng.contactlist.model.EventPublisher;

import java.util.Map;

/**
 * Class for publishing the payload of events events.
 */
public class PayloadInformationEvent {

    private int id;
    private Map<String, Object> newFields;

    public PayloadInformationEvent() {
    }

    public PayloadInformationEvent(int id, Map<String, Object> newFields) {
        this.id = id;
        this.newFields = newFields;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Map<String, Object> getNewFields() {
        return newFields;
    }

    public void setNewFields(Map<String, Object> newFields) {
        this.newFields = newFields;
    }
}
