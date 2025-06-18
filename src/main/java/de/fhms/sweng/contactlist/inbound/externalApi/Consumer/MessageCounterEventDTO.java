package de.fhms.sweng.contactlist.inbound.externalApi.Consumer;

public class MessageCounterEventDTO {

    public MessageCounterEventDTO() {
    }
    
    private int id;
    private int messageCounter;

    public MessageCounterEventDTO(int id, int messageCounter) {
        this.id = id;
        this.messageCounter = messageCounter;
    }

    @Override
    public String toString() {
        return "MessageCounterEvent{chatId=" + id + ", messageCounter=" + messageCounter + "}";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMessageCounter() {
        return messageCounter;
    }

    public void setMessageCounter(int messageCounter) {
        this.messageCounter = messageCounter;
    }
}
