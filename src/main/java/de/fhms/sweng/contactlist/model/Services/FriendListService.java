package de.fhms.sweng.contactlist.model.Services;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.ExceptionModel.*;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import de.fhms.sweng.contactlist.outbound.friendListRepository;

@Service
public class FriendListService {

    private static final Logger LOGGER = LoggerFactory.getLogger(FriendListService.class);
    private friendListRepository friendListRepository;
    private UserRepository userRepository;
    

    /**
     * Adds a new friend to the user's friend list by user ID.
     *
     * @param id The ID of the user whose friend list will be updated.
     * @param newFriend The new friend to be added to the friend list.
     * @return The updated FriendList object.
     * @throws Exception If the user or new friend is null, or if the user is not found, or if the friend is already in the friend list.
     */
    public FriendList addUserToFriendListFromId(int id, User newFriend) throws AlreadyInFriendListException, NotFoundException {
        LOGGER.info("Attempting to add a new friend to the friend list of user with ID {}", id);
        try {
            //Check if user or friend is null and if user is already in the Friendlist
            if (newFriend == null) throw new NotFoundException("newFriend is null");

            User user = userRepository.findById(id) //returns the new FriendList from db 
            .orElseThrow(() -> new NotFoundException("User with id" + id + " was not found after update."));
            
            //check if the friend is already in FriendList
            FriendList userFriendList = user.getFriendList();
            if (userFriendList.contains(newFriend)) {
            throw new AlreadyInFriendListException("User is already in the friend list."); } //if the user is already in the friendList
            
            userFriendList.addFriend(newFriend); //added the friend to the friendlist
            friendListRepository.save(userFriendList); 

            LOGGER.info("Successfully added a new friend to the friend list of user with ID {}", id);
            return userFriendList;

        } catch (AlreadyInFriendListException e) {
            LOGGER.error("Failed to add friend: {}", e.getMessage(), e);
            e.printStackTrace();
            throw new AlreadyInFriendListException(e.toString());

        } catch (NotFoundException e) {
            LOGGER.error("Unexpected error while adding friend: {}", e.getMessage(), e);
            e.printStackTrace();
            throw new NotFoundException(e.toString());
        }

    }

    /**
     * Removes a friend from the user's friend list by user ID.
     *
     * @param id The ID of the user whose friend list will be updated.
     * @param oldFriend The friend to be removed from the friend list.
     * @throws Exception If the user or friend is null, or if the user is not found, or if the friend is not in the friend list.
     */
    public void deleteUserFromFriendListFromId(int id, User oldFriend) throws Exception {
        LOGGER.info("Attempting to remove a friend from the friend list of user with ID {}", id);
        try {
            //Check if user or friend is null and if user is already in the Friendlist
            if ( oldFriend == null) throw new NotFoundException("newFriend is null");
            
            User user = userRepository.findById(id) //returns the new FriendList from db 
            .orElseThrow(() -> new Exception("User with id" + id + " was not found after update."));

            //check if the friend is already in FriendList
            FriendList userFriendList = user.getFriendList();
            if (userFriendList.contains(oldFriend)) {
            throw new AlreadyInFriendListException("User is already in the friend list."); } //if the user is already in the friendList
            
            userFriendList.removeFriend(oldFriend); //added the friend to the friendlist
            friendListRepository.save(userFriendList); //TODO IST DAS SO OKAY????

            LOGGER.info("Successfully removed a friend from the friend list of user with ID {}", id);

        } catch (AlreadyInFriendListException e) {
            LOGGER.error("Failed to remove friend: {}", e.getMessage(), e);
            e.printStackTrace();
            throw new AlreadyInFriendListException(e.toString());
    
        } catch (Exception e) {
            LOGGER.error("Unexpected error while removing friend: {}", e.getMessage(), e);
            e.printStackTrace();
            throw new Exception(e.toString());
        }
    
    }

        /**
     * Adds multiple new friends to the user's friend list by user ID.
     *
     * @param id The ID of the user whose friend list will be updated.
     * @param newFriends An array of new friends to be added to the friend list.
     * @return The updated FriendList object.
     * @throws Exception If the user or new friends are null, or if the user is not found.
     */
    public FriendList addManyUserToFriendListFromId(int id, FriendList newFriends) throws Exception {
        LOGGER.info("Attempting to add multiple friends to the friend list of user with ID {}", id);
        try {
            //Check if user or friend is null and if user is already in the Friendlist
            if (newFriends == null) throw new NotFoundException("newFriends are null");

            //find User via der Id und throwed halt ne Expcetion bei nem Fehler
            User user = userRepository.findById(id)
                .orElseThrow(() -> new Exception("User with id " + id + " was not found."));

            //check if the friend is already in FriendList
            FriendList userFriendList = user.getFriendList();
            for (User newFriend : newFriends) {
                if (!userFriendList.contains(newFriend)) {
                    userFriendList.addFriend(newFriend);
                }
            }

            //save the updated friend list to the database
            friendListRepository.save(userFriendList);

            LOGGER.info("Successfully added multiple friends to the friend list of user with ID {}", id);
            return userFriendList;

        } catch (AlreadyInFriendListException e) {
            LOGGER.error("Failed to add multiple friends: {}", e.getMessage(), e);
            e.printStackTrace();
            throw new AlreadyInFriendListException(e.toString());
        } catch (Exception e) {
            LOGGER.error("Unexpected error while adding multiple friends: {}", e.getMessage(), e);
            e.printStackTrace();
            throw new Exception(e.toString());
        }
    }

    /**
     * Removes multiple friends from the user's friend list by user ID.
     *
     * @param id The ID of the user whose friend list will be updated.
     * @param oldFriends An array of friends to be removed from the friend list.
     * @throws Exception If the user or old friends are null, or if the user is not found.
     */
    public void deleteManyUserFromFriendListFromId(int id, User[] oldFriends) throws Exception {
        LOGGER.info("Attempting to remove multiple friends from the friend list of user with ID {}", id);
        try {
            //Check if user or friend is null and if user is already in the Friendlist
            if (oldFriends == null) throw new NotFoundException("oldFriends is null");

            //find User via der Id und throwed halt ne Expcetion bei nem Fehler
            User user = userRepository.findById(id)
                .orElseThrow(() -> new Exception("User with id " + id + " was not found."));

            FriendList userFriendList = user.getFriendList();

            //check if the friend is already in FriendList
            for (User oldFriend : oldFriends) {
                if (userFriendList.contains(oldFriend)) {
                    userFriendList.removeFriend(oldFriend);
                }
            }
            friendListRepository.save(userFriendList); //save the updated friend list to the database

            LOGGER.info("Successfully removed multiple friends from the friend list of user with ID {}", id);

        } catch (AlreadyInFriendListException e) {
            LOGGER.error("Failed to remove multiple friends: {}", e.getMessage(), e);
            e.printStackTrace();
            throw new AlreadyInFriendListException(e.toString());
        } catch (Exception e) {
            LOGGER.error("Unexpected error while removing multiple friends: {}", e.getMessage(), e);
            e.printStackTrace();
            throw new Exception(e.toString());
        }
    }

    /// GET METHODS   /// GET METHODS   /// GET METHODS   /// GET METHODS   /// GET METHODS   /// GET METHODS   /// GET METHODS   /// GET METHODS 
    ///  /// GET METHODS  /// GET METHODS   /// GET METHODS   /// GET METHODS   /// GET METHODS   /// GET METHODS   /// GET METHODS   /// GET METHODS 
    ///  /// GET METHODS   /// GET METHODS   /// GET METHODS   /// GET METHODS   /// GET METHODS   /// GET METHODS   /// GET METHODS   /// GET METHODS 
    ///  /// GET METHODS   /// GET METHODS   /// GET METHODS   /// GET METHODS   /// GET METHODS   /// GET METHODS   /// GET METHODS   /// GET METHODS 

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
            if (fnList.contains(userFriend) ) { return true; }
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
    

    //TODO MAYBE: SameFriendList -> check if the friend is already in the friendlist 
    //TODO send/accept/rejectFriendRequest areFriends



}
