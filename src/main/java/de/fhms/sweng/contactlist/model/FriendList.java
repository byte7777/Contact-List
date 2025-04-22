package de.fhms.sweng.contactlist.model;

import java.util.List;
import de.fhms.sweng.contactlist.Exception.*;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import org.springframework.data.crossstore.ChangeSetPersister.NotFoundException;

@Entity
public class FriendList {

    //for DB 
    //ref to User -> many User can have 1 Friendlist
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user; 

    @Id
    @GeneratedValue
    private Long id;
    
        private List<User> friendList;
    
        //constructor
        public FriendList(List<User> friendList) {
            this.friendList = friendList;
    }

    //getter/setter

    public FriendList() {
        //TODO Auto-generated constructor stub
    }

    public List<User> getFriendList() {
        return friendList;
    }

    public void setFriendList(List<User> friendList) {
        this.friendList = friendList;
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
    public void addFriend(User user) throws Exception{
        if (user == null) {
            throw new NotFoundException();
        }
        friendList.add(user);
    }

     //removes a friend to the List and returns it
    public void removeFriend(User user) throws Exception{
        if (user == null) {
            throw new Exception("Not found friend");
        }
        friendList.remove(user);
        
    }

    

}
