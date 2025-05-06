package de.fhms.sweng.contactlist.inbound.dto;

import java.util.ArrayList;
import java.util.List;


public class FriendListDTO extends ArrayList<UserDTO> {

    private int id;
    private int userId;
    private List<UserDTO> friends;

    public FriendListDTO() {
        this.friends = new ArrayList<>();
    }

    public List<UserDTO> getFriends() {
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
