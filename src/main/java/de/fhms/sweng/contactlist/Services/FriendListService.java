package de.fhms.sweng.contactlist.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.Exception.AlreadyInFriendListException;
import de.fhms.sweng.contactlist.Exception.*;
import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.User;

@Service
public class FriendListService {
    
    public List<User> addUserToFriendList(User user, User newFriend) throws Exception {
        //Check if user or friend is null and if user is already in the Friendlist
        if (user == null || newFriend == null) throw new NotFoundException("User or given Friend is null");

        //to help to check the friendlist ?
       List<User> userFriendList = (List<User>) user.getFriendList();

        //check if the User is already in the friendlist
        if (userFriendList.contains(newFriend)) {
        throw new AlreadyInFriendListException("User is already in the friend list.");
        }
        
        //add the user to the FriendList and return it
        ((FriendList) user.getFriendList()).addFriend(newFriend);
        return (List<User>) user.getFriendList();
    }

    public List<User> deleteUserFromFriendList(User user, User oldFriend) throws Exception {
        //Check if user or friend is null and if user is already in the Friendlist
        if (user == null || oldFriend == null) throw new NotFoundException("User or given Friend is null");

        //to help to check the friendlist ?
       List<User> userFriendList = (List<User>) user.getFriendList();

        //check if the User is NOT!! already in the friendlist
        if (!userFriendList.contains(oldFriend)) {
        throw new AlreadyInFriendListException("User is already in the friend list.");
        }
        
        //remove the user to the FriendList and retrun it
        ((FriendList) user.getFriendList()).removeFriend(oldFriend);
        return (List<User>) user.getFriendList();
    }
}
