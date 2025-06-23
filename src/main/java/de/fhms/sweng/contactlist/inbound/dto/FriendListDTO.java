package de.fhms.sweng.contactlist.inbound.dto;

import java.util.ArrayList;
import java.util.List;

/**
 * Data Transfer Object (DTO) representing a list of friends for a user.
 * <p>
 * This class encapsulates the list of friends associated with a user, along with
 * the user's ID and the list's ID. It also provides a fallback list in case the backend
 * only supplies an array of friends instead of the expected structure.
 * </p>
 *
 * <p>
 * The {@code getFriends()} method will return the fallback list if the main friends list
 * is empty or null and the fallback list is available.
 * </p>
 *
 * @author michi
 */
public class FriendListDTO  {

    /**
     * The unique identifier of the friend list.
     */
    private int id;

    /**
     * The unique identifier of the user who owns this friend list.
     */
    private int userId;

    /**
     * The main list of friends (as UserDTOs).
     */
    private List<UserDTO> friends;

    /**
     * Fallback list of friends, used if the backend only supplies an array.
     */
    private List<UserDTO> fallbackList;

    /**
     * Default constructor initializing the friends list.
     */
    public FriendListDTO() {
        this.friends = new ArrayList<>();
    }

    /**
     * Returns the list of friends. If the main friends list is empty or null and the fallback list is available,
     * the fallback list is returned instead.
     * @return the list of friends
     */
    public List<UserDTO> getFriends() {
        // Falls friends leer, aber fallbackList da: gib die zurück!
        if ((friends == null || friends.isEmpty()) && fallbackList != null && !fallbackList.isEmpty()) {
            return fallbackList;
        }
        return friends;
    }

    /**
     * Sets the list of friends.
     * @param friends the list of friends to set
     * @return this FriendListDTO instance
     */
    public FriendListDTO setFriends(List<UserDTO> friends) {
        this.friends = friends;
        return this;
    }

    /**
     * Adds a friend to the friends list.
     * @param friend the UserDTO to add
     */
    public void addFriend(UserDTO friend) {
        this.friends.add(friend);
    }

    /**
     * Removes a friend from the friends list.
     * @param friend the UserDTO to remove
     */
    public void removeFriend(UserDTO friend) {
        this.friends.remove(friend);
    }

    /**
     * Sets the ID of the friend list.
     * @param id the friend list ID
     * @return this FriendListDTO instance
     */
    public FriendListDTO setId(int id) {
        this.id = id;
        return this;
    }

    /**
     * Gets the user ID associated with this friend list.
     * @return the user ID
     */
    public int getUserId() {
        return this.userId;
    }

    /**
     * Gets the ID of the friend list.
     * @return the friend list ID
     */
    public int getId() {
        return this.id;
    }
}