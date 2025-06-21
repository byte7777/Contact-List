package de.fhms.sweng.contactlist.inbound.dto;

import java.time.LocalDateTime;

import de.fhms.sweng.contactlist.model.FriendRequestStatus;


/**
 * Data Transfer Object (DTO) representing a friend request.
 * <p>
 * This class is used to transfer friend request data between different layers of the application.
 * It contains information about the sender, receiver, timestamp, status, and unique identifier of the friend request.
 * </p>
 *
 */
public class FriendRequestDTO {

    private int id;
    private int senderId;
    private int receiverId;
    private String timeStamp;
    FriendRequestStatus friendRequestStatus;

    public FriendRequestDTO() {
        this.timeStamp = LocalDateTime.now().toString();
    }

    public FriendRequestDTO(int senderId, int receiverId, int id) {
        this.id = id;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.timeStamp = LocalDateTime.now().toString();
    }
    
    public int getSenderId() {
        return senderId;
    }
    public FriendRequestDTO setSenderId(int sender) {
        this.senderId = sender;
        return this;
    }
    public int getReceiverId() {
        return receiverId;
    }
    public FriendRequestDTO setReceiverId(int receiver) {
        this.receiverId = receiver;
        return this;
    }
    public String getTimeStamp() {
        return timeStamp;
    }
    public FriendRequestDTO setTimeStamp(String timeStamp) {
        this.timeStamp = timeStamp;
        return this;
    }
    public FriendRequestStatus getFriendRequestStatus() {
        return friendRequestStatus;
    }
    public FriendRequestDTO setFriendRequestStatus(FriendRequestStatus friendRequestStatus) {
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