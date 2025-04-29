package de.fhms.sweng.contactlist.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.CascadeType;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import org.springframework.data.crossstore.ChangeSetPersister.NotFoundException;

@Entity
public class FriendList extends ArrayList<User> {

    @Id
    @GeneratedValue
    private int id;

    // Ein User besitzt genau eine FriendList
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Liste der Freunde dieses Users
    @ManyToMany
    @JoinTable(
        name = "user_friends",
        joinColumns = @JoinColumn(name = "friendlist_id"),
        inverseJoinColumns = @JoinColumn(name = "user_id"))
    private List<User> friendList;

    /* 
    //for DB 
    //ref to User -> one User can have 1 Friendlist
    @OneToOne(mappedBy = "friendList", cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id")
    private User user;  // Jeder User hat eine FriendList

    @Id
    @GeneratedValue
    private int id;
    
    @ManyToMany
    @JoinTable(
        name = "user_friends",
        joinColumns = @JoinColumn(name = "friendlist_id"),
        inverseJoinColumns = @JoinColumn(name = "user_id"))
    private List<User> friendList;  // Liste der Freunde des Users*/
  

    //getter/setter & constructor & java stuff

       //constructor
     public FriendList(List<User> friendList) {
        this.friendList = friendList;
}
    public FriendList(){ 
    }


    public List<User> getFriendList() {
        return friendList;
    }

    public void setFriendList(List<User> friendList) {
        this.friendList = friendList;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((friendList == null) ? 0 : friendList.hashCode());
        return result;
    }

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

    @Override
    public String toString() {
        return "FriendList [friendList=" + friendList + "]";
    }



    //methods ! ------------------------------------------------------------------------------------------


    //adds a friend to the List and returns it
    public void addFriend(User user) throws de.fhms.sweng.contactlist.model.ExceptionModel.NotFoundException {
        if (user == null) {
            throw new de.fhms.sweng.contactlist.model.ExceptionModel.NotFoundException("User is null");
        }
        friendList.add(user);
    }

     //removes a friend to the List and returns it
    public void removeFriend(User user) throws de.fhms.sweng.contactlist.model.ExceptionModel.NotFoundException{
        if (user == null) {
            throw new de.fhms.sweng.contactlist.model.ExceptionModel.NotFoundException("User is null");
        }
        friendList.remove(user);
        
    }

    public int getFriendListSize() {
        return friendList.size();
    }
    public boolean isFriendListEmpty() {
        return friendList.isEmpty();
    }
    public boolean isFriendInList(User user) {
        return friendList.contains(user);
    }
    public FriendList getUser() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getUser'");
    }
    public void setUser(User user2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setUser'");
    }

    

}
