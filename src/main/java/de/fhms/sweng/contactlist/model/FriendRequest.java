package de.fhms.sweng.contactlist.model;

import java.time.LocalDateTime;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class FriendRequest  {
    
    @Id
    @GeneratedValue
    private int id;

    @ManyToOne(cascade = CascadeType.ALL)
    private User sender;

    @ManyToOne(cascade = CascadeType.ALL)
    private User receiver;

    private LocalDateTime timeStamp;
    FriendRequestStatus friendRequestStatus;

    public FriendRequest() {}

    public FriendRequest(User sender, User receiver, FriendRequestStatus friendRequestStatus) {
        this.sender = sender;
        this.receiver = receiver;
        this.timeStamp = LocalDateTime.now();
        this.friendRequestStatus = friendRequestStatus;
    }
    
    public User getSender() {
        return sender;
    }
    public FriendRequest setSender(User sender) {
        this.sender = sender;
        return this;
    }
    public User getReceiver() {
        return receiver;
    }
    public FriendRequest setReceiver(User receiver) {
        this.receiver = receiver;
        return this;
    }
    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }
    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }
    public FriendRequestStatus getFriendRequestStatus() {
        return friendRequestStatus;
    }
    public FriendRequest setFriendRequestStatus(FriendRequestStatus friendRequestStatus) {
        this.friendRequestStatus = friendRequestStatus;
        return this;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
        
}
