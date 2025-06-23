package de.fhms.sweng.contactlist.inbound.dto;

import java.time.LocalDateTime;

import de.fhms.sweng.contactlist.model.FriendRequestStatus;

/**
 * Data Transfer Object (DTO) representing a friend request.
 * <p>
 * This class is used to transfer friend request data between different layers of the application.
 * It contains information about the sender, receiver, timestamp, status, and unique identifier of the friend request.
 * </p>
 */
public class FriendRequestDTO {

    /**
     * Unique identifier for the friend request.
     */
    private int id;

    /**
     * The ID of the user who sent the friend request.
     */
    private int senderId;

    /**
     * The ID of the user who receives the friend request.
     */
    private int receiverId;

    /**
     * The timestamp when the friend request was created (as a string).
     */
    private String timeStamp;

    /**
     * The status of the friend request (e.g., PENDING, ACCEPTED, DECLINED).
     */
    FriendRequestStatus friendRequestStatus;

    /**
     * Default constructor. Sets the timestamp to the current time.
     */
    public FriendRequestDTO() {
        this.timeStamp = LocalDateTime.now().toString();
    }

    /**
     * Constructs a FriendRequestDTO with sender, receiver, and ID.
     * Sets the timestamp to the current time.
     *
     * @param senderId   the ID of the sender
     * @param receiverId the ID of the receiver
     * @param id         the unique identifier for the friend request
     */
    public FriendRequestDTO(int senderId, int receiverId, int id) {
        this.id = id;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.timeStamp = LocalDateTime.now().toString();
    }

    /**
     * Gets the sender's user ID.
     * @return the sender's ID
     */
    public int getSenderId() {
        return senderId;
    }

    /**
     * Sets the sender's user ID.
     * @param sender the sender's ID
     * @return this FriendRequestDTO instance
     */
    public FriendRequestDTO setSenderId(int sender) {
        this.senderId = sender;
        return this;
    }

    /**
     * Gets the receiver's user ID.
     * @return the receiver's ID
     */
    public int getReceiverId() {
        return receiverId;
    }

    /**
     * Sets the receiver's user ID.
     * @param receiver the receiver's ID
     * @return this FriendRequestDTO instance
     */
    public FriendRequestDTO setReceiverId(int receiver) {
        this.receiverId = receiver;
        return this;
    }

    /**
     * Gets the timestamp of the friend request.
     * @return the timestamp as a string
     */
    public String getTimeStamp() {
        return timeStamp;
    }

    /**
     * Sets the timestamp of the friend request.
     * @param timeStamp the timestamp to set
     * @return this FriendRequestDTO instance
     */
    public FriendRequestDTO setTimeStamp(String timeStamp) {
        this.timeStamp = timeStamp;
        return this;
    }

    /**
     * Gets the status of the friend request.
     * @return the friend request status
     */
    public FriendRequestStatus getFriendRequestStatus() {
        return friendRequestStatus;
    }

    /**
     * Sets the status of the friend request.
     * @param friendRequestStatus the status to set
     * @return this FriendRequestDTO instance
     */
    public FriendRequestDTO setFriendRequestStatus(FriendRequestStatus friendRequestStatus) {
        this.friendRequestStatus = friendRequestStatus;
        return this;
    }

    /**
     * Gets the unique identifier of the friend request.
     * @return the friend request ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the friend request.
     * @param id the friend request ID
     */
    public void setId(int id) {
        this.id = id;
    }

}