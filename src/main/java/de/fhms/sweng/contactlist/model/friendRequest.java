package de.fhms.sweng.contactlist.model;

import jakarta.persistence.Entity;

@Entity
public class friendRequest  {
    
    private String sender;
    private String receiver;
    private Integer timeStamp;
    FriendRequestStatus friendRequestStatus;

    public friendRequest(String sender, String receiver, Integer timeStamp, FriendRequestStatus friendRequestStatus) {
        this.sender = sender;
        this.receiver = receiver;
        this.timeStamp = timeStamp;
        this.friendRequestStatus = friendRequestStatus;
    }
    
    public String getSender() {
        return sender;
    }
    public void setSender(String sender) {
        this.sender = sender;
    }
    public String getReceiver() {
        return receiver;
    }
    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }
    public Integer getTimeStamp() {
        return timeStamp;
    }
    public void setTimeStamp(Integer timeStamp) {
        this.timeStamp = timeStamp;
    }
    public FriendRequestStatus getFriendRequestStatus() {
        return friendRequestStatus;
    }
    public void setFriendRequestStatus(FriendRequestStatus friendRequestStatus) {
        this.friendRequestStatus = friendRequestStatus;
    }
    
        
}
