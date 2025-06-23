package de.fhms.sweng.contactlist.model.EventPublisher;

import java.util.Map;

/**
 * Class for publishing the payload of events.
 * <p>
 * This class encapsulates information about changes or updates to an entity,
 * typically used for event-driven architectures where only the changed fields
 * are sent as part of the event payload.
 * </p>
 *
 * <p>
 * Example usage:
 * <pre>
 *     Map&lt;String, Object&gt; changes = new HashMap&lt;&gt;();
 *     changes.put("email", "new@example.com");
 *     PayloadInformationEvent event = new PayloadInformationEvent(42, changes);
 * </pre>
 * </p>
 *
 * <ul>
 *   <li>{@code id}: The unique identifier of the entity or aggregate affected by the event.</li>
 *   <li>{@code newFields}: A map containing the names and new values of the fields that have changed.</li>
 * </ul>
 *
 * @author michi
 * @since 1.0
 */
public class PayloadInformationEvent {

    /**
     * The unique identifier of the entity or aggregate affected by the event.
     */
    private int id;

    /**
     * A map containing the names and new values of the fields that have changed.
     * The key is the field name, and the value is the new value for that field.
     */
    private Map<String, Object> newFields;

    /**
     * Default constructor.
     */
    public PayloadInformationEvent() {
    }

    /**
     * Constructs a PayloadInformationEvent with the given ID and changed fields.
     * @param id the unique identifier of the entity or aggregate
     * @param newFields a map of changed field names and their new values
     */
    public PayloadInformationEvent(int id, Map<String, Object> newFields) {
        this.id = id;
        this.newFields = newFields;
    }

    /**
     * Gets the unique identifier of the entity or aggregate.
     * @return the entity or aggregate ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the entity or aggregate.
     * @param id the entity or aggregate ID
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Gets the map of changed field names and their new values.
     * @return the map of new fields
     */
    public Map<String, Object> getNewFields() {
        return newFields;
    }

    /**
     * Sets the map of changed field names and their new values.
     * @param newFields the map of new fields
     */
    public void setNewFields(Map<String, Object> newFields) {
        this.newFields = newFields;
    }
}