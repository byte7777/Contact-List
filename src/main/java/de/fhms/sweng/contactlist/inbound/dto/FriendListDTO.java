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

    private int id;
    private int userId;
    private List<UserDTO> friends;

     // das ist die Notfall-Liste, falls das Backend nur ein Array liefert!
    private List<UserDTO> fallbackList;

    public FriendListDTO() {
        this.friends = new ArrayList<>();
    }

    public List<UserDTO> getFriends() {
        // Falls friends leer, aber fallbackList da: gib die zurück!
        if ((friends == null || friends.isEmpty()) && fallbackList != null && !fallbackList.isEmpty()) {
            return fallbackList;
        }
        return friends;
    }

    public FriendListDTO setFriends(List<UserDTO> friends) {
        this.friends = friends;
        return this;
    }

    public void addFriend(UserDTO friend) {
        this.friends.add(friend);
    }

    public void removeFriend(UserDTO friend) {
        this.friends.remove(friend);
    }

    public FriendListDTO setId(int id) {
        this.id = id;
        return this;
    }

    public int getUserId() {
        return this.userId;
    }

    public int getId() {
        return this.id;
    }
}
