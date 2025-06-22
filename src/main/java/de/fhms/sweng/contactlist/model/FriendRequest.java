package de.fhms.sweng.contactlist.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

/**
 * Entity representing a friend request between two users.
 * Stores the sender, receiver, timestamp, and status of the friend request.
 */
@Entity
public class FriendRequest  {
    
    @Id
    @GeneratedValue
    private int id;

    /**
     * The user who sent the friend request.
     */
    @ManyToOne
    private User sender;

    /**
     * The user who receives the friend request.
     */
    @ManyToOne
    private User receiver;

    /**
     * The timestamp when the friend request was created.
     */
    private LocalDateTime timeStamp;

    /**
     * The status of the friend request (e.g., PENDING, ACCEPTED, REJECTED).
     */
    FriendRequestStatus friendRequestStatus;

    /**
     * Default constructor.
     */
    public FriendRequest() {}

    /**
     * Constructs a FriendRequest with sender, receiver, and status.
     * Sets the timestamp to the current time.
     *
     * @param sender the user sending the request
     * @param receiver the user receiving the request
     * @param friendRequestStatus the status of the friend request
     */
    public FriendRequest(User sender, User receiver, FriendRequestStatus friendRequestStatus) {
        this.sender = sender;
        this.receiver = receiver;
        this.timeStamp = LocalDateTime.now();
        this.friendRequestStatus = friendRequestStatus;
    }
    
    /**
     * Gets the sender of the friend request.
     * @return the sender user
     */
    public User getSender() {
        return sender;
    }

    /**
     * Sets the sender of the friend request.
     * @param sender the sender user
     * @return this FriendRequest instance
     */
    public FriendRequest setSender(User sender) {
        this.sender = sender;
        return this;
    }

    /**
     * Gets the receiver of the friend request.
     * @return the receiver user
     */
    public User getReceiver() {
        return receiver;
    }

    /**
     * Sets the receiver of the friend request.
     * @param receiver the receiver user
     * @return this FriendRequest instance
     */
    public FriendRequest setReceiver(User receiver) {
        this.receiver = receiver;
        return this;
    }

    /**
     * Gets the timestamp when the friend request was created.
     * @return the timestamp
     */
    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    /**
     * Sets the timestamp for the friend request.
     * @param timeStamp the timestamp to set
     */
    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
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
     * @return this FriendRequest instance
     */
    public FriendRequest setFriendRequestStatus(FriendRequestStatus friendRequestStatus) {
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