package de.fhms.sweng.contactlist.inbound.dto;

import java.util.ArrayList;
import java.util.List;


//TODO MAybe noch ändern weil so komisch irgendwie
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

    public void setFriends(List<UserDTO> friends) {
        this.friends = friends;
    }

    public void addFriend(UserDTO friend) {
        this.friends.add(friend);
    }

    public void removeFriend(UserDTO friend) {
        this.friends.remove(friend);
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return this.userId;
    }

    public int getId() {
        return this.id;
    }
}
