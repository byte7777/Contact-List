package de.fhms.sweng.contactlist.model.Services.FriendListService;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.inbound.dto.FriendListDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.Exception.*;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import de.fhms.sweng.contactlist.outbound.friendListRepository;

@Service
public class AddDeleteFriendListService {

    private static final Logger LOGGER = LoggerFactory.getLogger(AddDeleteFriendListService.class);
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
    public FriendListDTO addUserToFriendListFromId(int id, UserDTO newFriendDTO) throws AlreadyInFriendListException, NotFoundException {
        LOGGER.info("Attempting to add a new friend to the friend list of user with ID {}", id);

            //Check if user or friend is null and if user is already in the Friendlist
            if (newFriendDTO == null) throw new NotFoundException("newFriend is null");

            User user = userRepository.findById(id) //returns the new FriendList from db 
            .orElseThrow(() -> new NotFoundException("User with id" + id + " was not found inside the DB"));
            
            //check if the friend is already in FriendList
            User newFriendEntity = createUser(newFriendDTO); //mapping for db
            FriendList userFriendList = user.getFriendList();
            if (userFriendList.contains(newFriendEntity)) {
            throw new AlreadyInFriendListException("User is already in the friend list."); } //if the user is already in the friendList
            
            userFriendList.addFriend(newFriendEntity); //added the friend to the friendlist
            friendListRepository.save(userFriendList); //update inside the db
            
            LOGGER.info("Successfully added a new friend to the friend list of user with ID {}", id);
            return createFriendListDTO(userFriendList);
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
        
            //Check if user or friend is null and if user is already in the Friendlist
            if ( oldFriend == null) throw new NotFoundException("newFriend is null");
            
            User user = userRepository.findById(id) //returns the new FriendList from db 
            .orElseThrow(() -> new Exception("User with id" + id + " was not found inside the DB"));

            //check if the friend is already in FriendList
            FriendList userFriendList = user.getFriendList();
            if (userFriendList.contains(oldFriend)) {
            throw new AlreadyInFriendListException("User is already in the friend list."); } //if the user is already in the friendList
            
            userFriendList.removeFriend(oldFriend); //added the friend to the friendlist
            friendListRepository.save(userFriendList); 

            LOGGER.info("Successfully removed a friend with the ID {} from the friend list of user with ID {}", id, oldFriend.getId());
    }



        /**
     * Adds multiple new friends to the user's friend list by user ID.
     *
     * @param id The ID of the user whose friend list will be updated.
     * @param newFriends An array of new friends to be added to the friend list.
     * @return The updated FriendList object.
     * @throws Exception If the user or new friends are null, or if the user is not found.
     */
    public FriendList addManyUserToFriendListFromId(int id, FriendList newFriends) throws NotFoundException {
        LOGGER.info("Attempting to add multiple friends to the friend list of user with ID {}", id);

            //Check if user or friend is null and if user is already in the Friendlist
            if (newFriends == null) throw new NotFoundException("newFriends are null");

            //find User via der Id und throwed halt ne Expcetion bei nem Fehler
            User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User with id " + id + " was not found inside the DB."));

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
                .orElseThrow(() -> new Exception("User with id " + id + " was not found inside the DB."));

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

     //mapping from DTO TO USER for DB 
     private UserDTO createUserDTO(User userEnitiy) {
        return new UserDTO()
        .setFirstname(userEnitiy.getFirstname())
        .setLastname(userEnitiy.getLastname())
        .setAge(userEnitiy.getAge())
        .setBirthday(userEnitiy.getBirthday())
        .setNumber(userEnitiy.getNumber())
        .setPassword(userEnitiy.getPassword()) 
        .setEmail(userEnitiy.getEmail())
        .setNotes(userEnitiy.getNotes()); 
    }

    //mapping from dto to user 
    private User createUser(UserDTO userDTO) {
        return new User()
        .setFirstname(userDTO.getFirstname())
        .setLastname(userDTO.getLastname())
        .setAge(userDTO.getAge())
        .setBirthday(userDTO.getBirthday())
        .setNumber(userDTO.getNumber())
        .setPassword(userDTO.getPassword()) 
        .setEmail(userDTO.getEmail())
        .setNotes(userDTO.getNotes()); 
    }

    private FriendListDTO createFriendListDTO(FriendList friendList) {
        List<User> usersFriendList = friendList.getFriendList();
        List<UserDTO> usersFriendListDtos = usersFriendList.stream()
            .map(user -> this.createUserDTO(user))
            .collect(Collectors.toList());
        return new FriendListDTO()
        .setFriends(usersFriendListDtos); //TODO
    }

}
