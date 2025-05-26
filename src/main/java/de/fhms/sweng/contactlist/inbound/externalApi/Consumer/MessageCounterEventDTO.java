package de.fhms.sweng.contactlist.inbound.externalApi.Consumer;

public class MessageCounterEventDTO {
    
    private int id;
    private int messageCounter;


    @Override
    public String toString() {
        return "MessageCounterEvent{chatId=" + id + ", messageCounter=" + messageCounter + "}";
    }

    public int getId() {
        return id;
    }

    public void setChatId(int id) {
        this.id = id;
    }

    public int getMessageCounter() {
        return messageCounter;
    }

    public void setMessageCounter(int messageCounter) {
        this.messageCounter = messageCounter;
    }
}
