package de.fhms.sweng.contactlist.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;

/**
 * Entity representing a user's friend list.
 * Each user has exactly one FriendList, which contains a list of User friends.
 * Provides methods to add, remove, and check friends, as well as utility methods for list management.
 */
@Entity
public class FriendList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    /**
     * The user who owns this friend list.
     * Each user has exactly one FriendList.
     */
    @OneToOne(orphanRemoval = true)
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    /**
     * List of friends for this user.
     */
    @ManyToMany
    @JoinTable(
        name = "user_friends",
        joinColumns = @JoinColumn(name = "friend_list_id"),
        inverseJoinColumns = @JoinColumn(name = "friend_id"))
    private List<User> friendList = new ArrayList<>();

    /**
     * Constructs a FriendList with the given list of friends.
     * @param friendList the initial list of friends
     */
    public FriendList(List<User> friendList) {
        this.friendList = new ArrayList<>();
    }

    /**
     * Default constructor.
     */
    public FriendList(){}

    /**
     * Gets the list of friends.
     * @return the list of User friends
     */
    public List<User> getFriendList() {
        return friendList;
    }

    /**
     * Adds a user to the friend list.
     * @param user the user to add
     * @return true if the user was added, false otherwise
     */
    public boolean add(User user) {
        return friendList.add(user);
    }

    /**
     * Checks if the friend list contains the given user.
     * @param user the user to check
     * @return true if the user is in the friend list, false otherwise
     */
    public boolean contains(User user) {
        if (user.getFriendList() == null) return false;
        return friendList.contains(user);
    }

    /**
     * Removes a user from the friend list.
     * @param user the user to remove
     */
    public void remove(User user) {
        friendList.remove(user);
    }

    /**
     * Gets the index of a user in the friend list.
     * @param user the user to find
     * @return the index of the user, or -1 if not found
     */
    public int indexOf(User user) {
        return friendList.indexOf(user); 
    }

    /**
     * Gets the user at the specified index in the friend list.
     * @param index the index of the user
     * @return the User at the given index
     */
    public User get(int index) {
        return friendList.get(index);
    }

    /**
     * Sets the friend list to the given list.
     * @param friendList the new list of friends
     * @return this FriendList instance
     */
    public FriendList setFriendList(List<User> friendList) {
        this.friendList = friendList;
        return this;
    }

    /**
     * Gets the unique identifier of the friend list.
     * @return the friend list ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the friend list.
     * @param id the friend list ID
     * @return this FriendList instance
     */
    public FriendList setId(int id) {
        this.id = id;
        return this;
    }

    @Generated("jacoco-exclude")
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((friendList == null) ? 0 : friendList.hashCode());
        return result;
    }

    @Generated("jacoco-exclude")
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        FriendList other = (FriendList) obj;
        if (friendList == null) {
            if (other.friendList != null)
                return false;
        } else if (!friendList.equals(other.friendList))
            return false;
        return true;
    }

    @Generated("jacoco-exclude")
    @Override
    public String toString() {
        return "FriendList [friendList=" + friendList + "]";
    }

    /**
     * Gets the size of the friend list.
     * @return the number of friends
     */
    public int getFriendListSize() {
        return friendList.size();
    }

    /**
     * Checks if the friend list is empty.
     * @return true if the friend list is empty, false otherwise
     */
    public boolean isFriendListEmpty() {
        return friendList.isEmpty();
    }

    /**
     * Checks if a user is in the friend list.
     * @param user the user to check
     * @return true if the user is in the friend list, false otherwise
     */
    public boolean isFriendInList(User user) {
        return friendList.contains(user);
    }
}