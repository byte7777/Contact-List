package de.fhms.sweng.contactlist.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.Exception.*;
import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@Service
public class FriendListService {

    private UserRepository userRepository;
    

    //mabye das nochmal anpassen ? -> weil nicht typsicher
    //TODO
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

      //mabye das nochmal anpassen ? -> weil nicht typsicher
    //TODO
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




        //um die FriendList von einem user zu bekommen
    public FriendList getFriendListById(int id) throws NotFoundException, Exception {
        //find User via der Id und throwed halt ne Expcetion bei nem Fehler 
        try {
            User user = userRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("User not found with Id: "+ id));

            //get FrindList and validdate
            FriendList fnList = user.getFriendList();
            if(fnList == null) throw new FriendListNotFound("FriendList is null");
            return fnList;

            //Catch teil 
        } catch (NotFoundException e) { 
            e.printStackTrace();
            throw new NotFoundException("User does not have a Fristname or lastname");
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception("Unknown Error while fetching the fullname of the User");
        }

    }
}
