package de.fhms.sweng.contactlist.model.Services.FriendListService;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.ExceptionModel.AlreadyInFriendListException;
import de.fhms.sweng.contactlist.model.ExceptionModel.FriendListNotFound;
import de.fhms.sweng.contactlist.model.ExceptionModel.NotFoundException;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import de.fhms.sweng.contactlist.outbound.friendListRepository;

public class GetFriendListService {
    
    private static final Logger LOGGER = LoggerFactory.getLogger(AddDeleteFriendListService.class);
    private friendListRepository friendListRepository;
    private UserRepository userRepository;

     /**
     * Retrieves One Friend of friend list of a user by user ID.
     *
     * @param id The ID of the user whose friend list will be retrieved.
     * @return The FriendList object of the user.
     * @throws NotFoundException If the user or their friend list is not found.
     * @throws Exception If an unknown error occurs while fetching the friend list.
     */
    public User getOneFriendFromFriendListById(int idUser, int idFriend) throws NotFoundException, Exception {
        LOGGER.info("Fetching the friend list of user with ID {}", idUser);
        try {
            //get from DB User 
            User user = userRepository.findById(idUser)
            .orElseThrow(() -> new NotFoundException("User not found with Id: "+ idUser));
            //get friend from DB 
            User userFriend = userRepository.findById(idFriend)
            .orElseThrow(() -> new NotFoundException("User not found with Id: "+ idUser));

            //get FrindList and then get the Friend and validdate
            FriendList fnList = user.getFriendList();
            int indexFriend = fnList.indexOf(userFriend);
            if(indexFriend == -1) { throw new NotFoundException("Friend was not Found inside the Users FriendList"); }
            LOGGER.info("Successfully fetched the friend list of user with ID {}", idUser);
            User friend = fnList.get(indexFriend);
            return friend;

        } catch (NotFoundException e) { 
            LOGGER.error("Failed to fetch friend list: {}", e.getMessage(), e);
            e.printStackTrace();
            throw new NotFoundException("User does not have a Fristname or lastname");
        } catch (Exception e) {
            LOGGER.error("Unexpected error while fetching friend list: {}", e.getMessage(), e);
            e.printStackTrace();
            throw new Exception("Unknown Error while fetching the fullname of the User");
        }

    }

    /**
     * Retrieves all friends from the user's friend list by user ID.
     *
     * @param id The ID of the user whose friend list will be retrieved.
     * @return A list of User objects representing the friends in the user's friend list.
     * @throws Exception If the user is not found or if an unknown error occurs.
     * @throws FriendListNotFound If the friend list is not found or is null.
     * @throws NotFoundException If the user is not found.
     * @throws AlreadyInFriendListException If the user is already in the friend list.
     * @throws UserNotFoundException If the user is not found.
     */
    public List<User> getAllFriendsById(int id) throws Exception {
        LOGGER.info("Fetching all friends of user with ID {}", id); 
        try {
            //find User via der Id und throwed halt ne Expcetion bei nem Fehler
            User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User with id " + id + " was not found."));

            //get FrindList and validate
            FriendList fnList = user.getFriendList();
            List<User> allFriends = fnList.getFriendList(); //get all friends from the friendlist
            if(allFriends == null) throw new FriendListNotFound("FriendList is null"); 

            LOGGER.info("Successfully fetched all friends of user with ID {}", id);
            return allFriends;

        } catch (Exception e) {
            LOGGER.error("Unexpected error while fetching all friends: {}", e.getMessage(), e);
            e.printStackTrace();
            throw new Exception("Unknown Error while fetching the fullname of the User");
        }
    }
    
    public boolean checkIfAreFriends(int idUser, int idUserFriend) throws Exception {
        try {
            //get User from DB
            User user = userRepository.findById(idUser)
            .orElseThrow(() -> new NotFoundException("User with id " + idUser + " was not found."));

             //get friend from DB 
             User userFriend = userRepository.findById(idUserFriend)
             .orElseThrow(() -> new NotFoundException("User not found with Id: "+ idUser));

            //get FriendList and check
            FriendList fnList = user.getFriendList();
            if (fnList.contains(userFriend) ) return true; 
            return false;
    
        //catch teil 
        }  catch (NotFoundException e) { 
            LOGGER.error("Failed to fetch friend list: {}", e.getMessage(), e);
            e.printStackTrace();
            throw new NotFoundException("User does not have a Fristname or lastname");
        } catch (Exception e) {
            LOGGER.error("Unexpected error while fetching all friends: {}", e.getMessage(), e);
            e.printStackTrace();
            throw new Exception("Unknown Error while fetching the fullname of the User");
        }
    
    }
}
