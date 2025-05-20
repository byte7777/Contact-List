package de.fhms.sweng.contactlist.model.Services.FriendListService;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.inbound.dto.FriendListDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Exception.AlreadyInFriendListException;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.FriendListRepository;
import de.fhms.sweng.contactlist.outbound.UserRepository;

@Service
public class ManageFriendListService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ManageFriendListService.class);
    private FriendListRepository friendListRepository;
    private UserRepository userRepository;
    

    /**
     * Adds a new friend to the user's friend list by user ID.
     *
     * @param id The ID of the user whose friend list will be updated.
     * @param newFriendDTO The new friend (as UserDTO) to be added to the friend list.
     * @return The updated FriendListDTO object.
     * @throws AlreadyInFriendListException If the friend is already in the user's friend list.
     * @throws NotFoundException If the user is not found in the database.
     * @throws IllegalArgumentException If the new friend is null.
     */
    public FriendListDTO addUserToFriendListFromId(int id, UserDTO newFriendDTO) throws AlreadyInFriendListException, NotFoundException, IllegalArgumentException {
        LOGGER.trace("Attempting to add a new friend to the friend list of user with ID {}", id);
            //mapping
            User newFriendEntity = createUser(newFriendDTO);

            //Check if user or friend is null 
            if (newFriendEntity == null) throw new IllegalArgumentException("newFriend is null");

            User user = userRepository.findById(id) //returns the new FriendList from db 
            .orElseThrow(() -> new NotFoundException("User with id" + id + " was not found inside the DB"));
            
            //check if the friend is already in FriendList
            FriendList userFriendList = user.getFriendList();
            if (userFriendList.contains(newFriendEntity)) {
            throw new AlreadyInFriendListException("User is already in the friend list."); } //if the user is already in the friendList
            
            //add friends from boths sides to the FriendList
            FriendList userFriendListFromFriend = newFriendEntity.getFriendList();
            if (userFriendListFromFriend.contains(user)) {
                throw new AlreadyInFriendListException("User is already in the friend list."); } //if the user is already in the friendList

            userFriendList.addFriend(newFriendEntity); //added the friend to the friendlist
            userFriendListFromFriend.add(user);

            friendListRepository.save(userFriendList); //update inside the db
            friendListRepository.save(userFriendListFromFriend);
            
            LOGGER.info("Successfully added a new friend to the friend list of user with ID {}", id);
            return createFriendListDTO(userFriendList);
    }

    /**
     * Removes a friend from the user's friend list by user ID.
     *
     * @param id The ID of the user whose friend list will be updated.
     * @param oldFriend The friend (as UserDTO) to be removed from the friend list.
     * @throws NotFoundException If the user is not found in the database.
     * @throws AlreadyInFriendListException If the friend is not in the user's friend list.
     * @throws IllegalArgumentException If the friend is null.
     */
    public void deleteUserFromFriendListFromId(int id, UserDTO oldFriend) throws NotFoundException, AlreadyInFriendListException, IllegalArgumentException {
        LOGGER.trace("Attempting to remove a friend from the friend list of user with ID {}", id);
            User oldFriendEntity = createUser(oldFriend);

            //Check if user or friend is null and if user is already in the Friendlist
            if ( oldFriend == null) throw new IllegalArgumentException("newFriend is null");
            
            User user = userRepository.findById(id) //returns the new FriendList from db 
            .orElseThrow(() -> new NotFoundException("User with id" + id + " was not found inside the DB"));

            //check if the friend is not in FriendList
            FriendList userFriendList = user.getFriendList();
            if (!userFriendList.contains(oldFriendEntity)) {
            throw new AlreadyInFriendListException("User is not in the friend list."); } //if the user is already in the friendList
            
            userFriendList.removeFriend(oldFriendEntity); //remove the friend to the friendlist
            friendListRepository.save(userFriendList); 

            LOGGER.info("Successfully removed a friend with the ID {} from the friend list of user with ID {}", id, oldFriend.getId());
    }

        /**
     * Adds multiple new friends to the user's friend list by user ID.
     *
     * @param id The ID of the user whose friend list will be updated.
     * @param newFriends A list of new friends (as UserDTO) to be added to the friend list.
     * @return The updated FriendListDTO object.
     * @throws NotFoundException If the user is not found in the database.
     * @throws IllegalArgumentException If the list of new friends is null.
     */
    public FriendListDTO addManyUserToFriendListFromId(int id, List<UserDTO> newFriends) throws NotFoundException, IllegalArgumentException {
        LOGGER.info("Attempting to add multiple friends to the friend list of user with ID {}", id);
            List<User> newFriendsList = createUserEntityList(newFriends);

            //Check if user or friend is null and if user is already in the Friendlist
            if (newFriends == null) throw new IllegalArgumentException("newFriends are null");

            //find User via der Id und throwed halt ne Expcetion bei nem Fehler
            User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User with id " + id + " was not found inside the DB."));

            //check if the friend is already in FriendList
            FriendList userFriendList = user.getFriendList();
            for (User newFriend : newFriendsList) {
                if (!userFriendList.contains(newFriend)) {
                    userFriendList.addFriend(newFriend);
                }
            }

            //save the updated friend list to the database
            friendListRepository.save(userFriendList);

            LOGGER.info("Successfully added multiple friends to the friend list of user with ID {}", id);
            return createFriendListDTO(userFriendList);
    }

    /**
     * Removes multiple friends from the user's friend list by user ID.
     *
     * @param id The ID of the user whose friend list will be updated.
     * @param oldFriends A list of friends (as UserDTO) to be removed from the friend list.
     * @throws NotFoundException If the user is not found in the database.
     * @throws IllegalArgumentException If the list of friends to be removed is null.
     */
    public void deleteManyUserFromFriendListFromId(int id, List<UserDTO> oldFriends) throws NotFoundException, IllegalArgumentException {
        LOGGER.info("Attempting to delete multiple friends to the friend list of user with ID {}", id);
        List<User> oldFriendsList = createUserEntityList(oldFriends);

        //Check if user or friend is null and if user is already in the Friendlist
        if (oldFriends == null) throw new IllegalArgumentException("newFriends are null");

        //find User via der Id und throwed halt ne Expcetion bei nem Fehler
        User user = userRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("User with id " + id + " was not found inside the DB."));

        //check if the friend is already in FriendList
        FriendList userFriendList = user.getFriendList();
        for (User oldFriend : oldFriendsList) {
            if (!userFriendList.contains(oldFriend)) {
                userFriendList.removeFriend(oldFriend);
            }
        }

        //save the updated friend list to the database
        friendListRepository.save(userFriendList);

    LOGGER.info("Successfully deleted multiple friends from the friend list of user with ID {}", id);  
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


    private List<User> createUserEntityList(List<UserDTO> userDTOs) {
        return userDTOs.stream()
            .map(this::createUser) 
            .collect(Collectors.toList());
    }
    
    
    

}
