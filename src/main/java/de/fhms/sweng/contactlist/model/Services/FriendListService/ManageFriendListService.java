package de.fhms.sweng.contactlist.model.Services.FriendListService;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.inbound.dto.FriendListDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Exception.AlreadyInFriendListException;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.outbound.FriendListRepository;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import jakarta.annotation.Generated;
import jakarta.transaction.Transactional;

/**
 * Service for managing a user's friend list.
 * Provides methods to add, remove, and manage friends in a user's friend list,
 * including support for batch operations and mapping between User and UserDTO.
 * Handles bidirectional friendship and ensures consistency in the database.
 */
/**
 * Service class for managing the friend list of users.
 * <p>
 * Provides methods to add and remove friends from a user's friend list,
 * ensuring bidirectional consistency and handling various edge cases such as
 * duplicate entries and missing users.
 * </p>
 * <p>
 * This service interacts with the {@link FriendListRepository} and {@link UserRepository}
 * to persist changes and retrieve user and friend list data from the database.
 * </p>
 * <p>
 * All operations are transactional and exceptions are thrown for invalid operations,
 * such as adding a friend who is already present or removing a friend who does not exist.
 * </p>
 *
 * <ul>
 *   <li>{@link #addUserToFriendListFromId(int, UserDTO)}: Adds a new friend to a user's friend list.</li>
 *   <li>{@link #deleteUserFromFriendListFromId(int, UserDTO)}: Removes a friend from a user's friend list.</li>
 *   <li>Helper methods for mapping between entity and DTO representations.</li>
 * </ul>
 *
 * <b>Exceptions:</b>
 * <ul>
 *   <li>{@link AlreadyInFriendListException} if a friend is already present or not present as required.</li>
 *   <li>{@link NotFoundException} if a user or friend cannot be found in the database.</li>
 *   <li>{@link IllegalArgumentException} if input parameters are invalid.</li>
 * </ul>
 *
 * <b>Logging:</b>
 * <ul>
 *   <li>Logs trace and info messages for friend list operations.</li>
 * </ul>
 *
 */
@Service
@Transactional
public class ManageFriendListService {

    private static final Logger LOGGER = LoggerFactory.getLogger(ManageFriendListService.class);
    @Autowired
    private FriendListRepository friendListRepository;
    @Autowired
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
            //Check if user or friend is null 
            if (newFriendDTO == null) throw new IllegalArgumentException("newFriend is null");

            //mapping
            User newFriendEntity = createUser(newFriendDTO);

            User user = userRepository.findById(id) //returns the new FriendList from db 
            .orElseThrow(() -> new NotFoundException("User with id " + id + " was not found inside the DB"));

            //check if the friend is already in FriendList
            FriendList userFriendList = user.getFriendList();

            if (userFriendList.contains(newFriendEntity)) {
            throw new AlreadyInFriendListException("User is already in the friend list."); } //if the user is already in the friendList

            //check friends from boths sides to the FriendList
           FriendList userFriendListFromFriend = newFriendEntity.getFriendList();
            if (userFriendListFromFriend == null) {
                userFriendListFromFriend = new FriendList();
                newFriendEntity.setFriendList(userFriendListFromFriend);
            }

           if (userFriendListFromFriend.contains(user)) {
               throw new AlreadyInFriendListException("User is already in the friend list."); } //if the user is already in the friendList
            
            userFriendList.add(newFriendEntity); //added the friend to the friendlist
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
        if (oldFriend == null) throw new IllegalArgumentException("oldFriend is null");

        User user = userRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("User with id " + id + " was not found inside the DB"));

        User oldFriendEntity = userRepository.findById(oldFriend.getId())
            .orElseThrow(() -> new NotFoundException("Friend not found in DB"));

        FriendList userFriendList = user.getFriendList();
        FriendList oldFriendList = oldFriendEntity.getFriendList();

        if (!userFriendList.getFriendList().contains(oldFriendEntity)) {
            throw new AlreadyInFriendListException("User is not in the friend list.");
        }

        // Entferne beidseitig
        userFriendList.getFriendList().remove(oldFriendEntity);
        oldFriendList.getFriendList().remove(user);

        friendListRepository.save(userFriendList);
        friendListRepository.save(oldFriendList);

        LOGGER.info("Successfully removed a friend with the ID {} from the friend list of user with ID {}", id, oldFriend.getId());
    }

      /**
     * Maps a {@link User} entity to a {@link UserDTO}.
     * <p>
     * Copies all relevant fields from the User entity to a new UserDTO instance.
     * </p>
     *
     * @param userEnitiy the User entity to map
     * @return a UserDTO with the mapped fields
     */
    @Generated("jacoco-exclude")
    public UserDTO createUserDTO(User userEnitiy) {
        return new UserDTO()
        .setId(userEnitiy.getId())
        .setFirstname(userEnitiy.getFirstname())
        .setLastname(userEnitiy.getLastname())
        .setAge(userEnitiy.getAge())
        .setBirthday(userEnitiy.getBirthday())
        .setNumber(userEnitiy.getNumber())
        .setPassword(userEnitiy.getPassword()) 
        .setEmail(userEnitiy.getEmail())
        .setNotes(userEnitiy.getNotes()); 
    }

    /**
     * Maps a {@link UserDTO} to a {@link User} entity.
     * <p>
     * Copies all relevant fields from the UserDTO to a new User entity.
     * If the UserDTO contains a FriendListDTO, it is also mapped.
     * </p>
     *
     * @param userDTO the UserDTO to map
     * @return a User entity with the mapped fields
     */
    @Generated("jacoco-exclude")
    private User createUser(UserDTO userDTO) {
       User user = new User()
        .setId(userDTO.getId())
        .setFirstname(userDTO.getFirstname())
        .setLastname(userDTO.getLastname())
        .setAge(userDTO.getAge())
        .setBirthday(userDTO.getBirthday())
        .setNumber(userDTO.getNumber())
        .setPassword(userDTO.getPassword()) 
        .setEmail(userDTO.getEmail())
        .setNotes(userDTO.getNotes()); 

            if (userDTO.getFriendListDTO() != null) {
            user.setFriendList(mapToFriendList(userDTO.getFriendListDTO())); // ← eigene Mapping-Methode 
            } 

        return user;
    }

    /**
     * Maps a {@link FriendListDTO} to a {@link FriendList} entity.
     * <p>
     * Converts each UserDTO in the FriendListDTO to a User entity and adds them to the FriendList.
     * </p>
     *
     * @param dto the FriendListDTO to map
     * @return a FriendList entity with the mapped friends
     */
    private FriendList mapToFriendList(FriendListDTO dto) {
        FriendList list = new FriendList();
        List<User> mappedFriends = dto.getFriends().stream()
            .map(this::createUser) // falls du UserDTOs hast
            .collect(Collectors.toList());
        list.setFriendList(mappedFriends);
        return list;
    }

    /**
     * Maps a {@link FriendList} entity to a {@link FriendListDTO}.
     * <p>
     * Converts each User in the FriendList to a UserDTO and adds them to the FriendListDTO.
     * </p>
     *
     * @param friendList the FriendList entity to map
     * @return a FriendListDTO with the mapped friends
     */
    private FriendListDTO createFriendListDTO(FriendList friendList) {
        List<User> usersFriendList = friendList.getFriendList();
        List<UserDTO> usersFriendListDtos = usersFriendList.stream()
            .map(user -> this.createUserDTO(user))
            .collect(Collectors.toList());
        return new FriendListDTO()
        .setFriends(usersFriendListDtos); 
    }  

}
