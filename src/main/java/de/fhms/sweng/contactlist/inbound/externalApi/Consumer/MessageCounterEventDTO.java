package de.fhms.sweng.contactlist.inbound.externalApi.Consumer;

/**
 * Data Transfer Object (DTO) for representing a message counter event.
 * Contains the chat ID and the current message counter value.
 * Used for transferring message counter information between services or components.
 */
public class MessageCounterEventDTO {

    public MessageCounterEventDTO() {
    }
    
    private int id;
    private int messageCounter;

    /**
     * Constructs a MessageCounterEventDTO with the specified id and message counter.
     *
     * @param id the chat or event ID
     * @param messageCounter the current message counter value
     */
    public MessageCounterEventDTO(int id, int messageCounter) {
        this.id = id;
        this.messageCounter = messageCounter;
    }

    @Override
    public String toString() {
        return "MessageCounterEvent{chatId=" + id + ", messageCounter=" + messageCounter + "}";
    }

    /**
     * Gets the chat or event ID.
     *
     * @return the ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the chat or event ID.
     *
     * @param id the ID to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Gets the message counter value.
     *
     * @return the message counter
     */
    public int getMessageCounter() {
        return messageCounter;
    }

    /**
     * Sets the message counter value.
     *
     * @param messageCounter the message counter to set
     */
    public void setMessageCounter(int messageCounter) {
        this.messageCounter = messageCounter;
    }
}