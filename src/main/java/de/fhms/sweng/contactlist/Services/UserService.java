package de.fhms.sweng.contactlist.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister.NotFoundException;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.Exception.*;
import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.UserRepository;


@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void saveUser(User user) throws NotFoundExpetion{
        if (user == null)  throw new NotFoundExpetion("User not Found"); 
        userRepository.save(user);
    }

    public User getUserByFirstName(User user) throws NotFoundExpetion {
        if (user == null)  throw new NotFoundExpetion("User not Found"); 
        return userRepository.findByfirstname(user.getFirstname());
    }

    public User getUserByLastName(User user) throws NotFoundExpetion {
        if (user == null)  throw new NotFoundExpetion("User not Found"); 
        return userRepository.findByfirstname(user.getLastname());
    }

    public User getUserByAge(User user) throws NotFoundExpetion {
        if (user == null)  throw new NotFoundExpetion("User not Found"); 
        return userRepository.findByage(user.getAge());
    }

    public User getUserByBirthday(User user) throws NotFoundExpetion {
        if (user == null) throw new NotFoundExpetion("User not Found");
        return userRepository.findBybirthday(user.getBirthday());
    }
    
    public User getUserByEmail(User user) throws NotFoundExpetion {
        if (user == null) throw new NotFoundExpetion("User not Found");
        return userRepository.findByemail(user.getEmail());
    }

    //
    // Service Methods for other classes 
    //

    public List<User> addUserToFriendList(User user, User newFriend) throws Exception {
        //Check if user or friend is null and if user is already in the Friendlist
        if (user == null || newFriend == null) throw new NotFoundException();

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
        if (user == null || oldFriend == null) throw new NotFoundException();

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









    //test ding 
    public void testUser () {
        User user = new User("Ilyas", "Charrar", 36)
                        .setEmail("ilyas.charrar@test.com");
        user.setEmail("null");
    }

}
