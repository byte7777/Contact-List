package de.fhms.sweng.contactlist.model.Services.FriendListService;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import de.fhms.sweng.contactlist.inbound.dto.FriendListDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.FriendList;
import de.fhms.sweng.contactlist.model.User;
import de.fhms.sweng.contactlist.model.Exception.AlreadyInFriendListException;
import de.fhms.sweng.contactlist.model.Exception.FriendListNotFound;
import de.fhms.sweng.contactlist.model.Exception.NotFoundException;
import de.fhms.sweng.contactlist.outbound.UserRepository;
import jakarta.annotation.Generated;
import de.fhms.sweng.contactlist.outbound.FriendListRepository;

@Service
public class GetFriendListService {

    private static final Logger LOGGER = LoggerFactory.getLogger(GetFriendListService.class);
    @Autowired
    private FriendListRepository friendListRepository;
    @Autowired
    private UserRepository userRepository;

    /**
     * Retrieves one friend from the user's friend list by user ID and friend ID.
     *
     * @param idUser The ID of the user whose friend list will be checked.
     * @param idFriend The ID of the friend to retrieve.
     * @return The UserDTO of the friend.
     * @throws NotFoundException If the user or the friend is not found in the database, or if the friend is not in the user's friend list.
     */
    public UserDTO getOneFriendFromFriendListById(int idUser, int idFriend) throws NotFoundException {
        LOGGER.trace("Started getOneFriendFromFriendListById for user ID {} and friend ID {}", idUser, idFriend);
        LOGGER.info("Fetching one friend with ID {} from the friend list of user with ID {}", idFriend, idUser);
        
        User user = userRepository.findById(idUser)
            .orElseThrow(() -> new NotFoundException("User not found with Id: " + idUser));
        LOGGER.debug("User with ID {} found in the database", idUser);

        User userFriend = userRepository.findById(idFriend)
            .orElseThrow(() -> new NotFoundException("User not found with Id: " + idFriend));
        LOGGER.debug("Friend with ID {} found in the database", idFriend);

        FriendList fnList = user.getFriendList();
        LOGGER.trace("Retrieved friend list for user ID {}", idUser);
        
        int indexFriend = fnList.indexOf(userFriend);
        if (indexFriend == -1) {
            LOGGER.warn("Friend with ID {} not found in the friend list of user ID {}", idFriend, idUser);
            throw new NotFoundException("Friend was not found inside the user's friend list");
        }
        LOGGER.info("Successfully fetched friend with ID {} from the friend list of user ID {}", idFriend, idUser);
        User friend = fnList.get(indexFriend);
        return createUserDTO(friend);
    }

    /**
     * Retrieves all friends from the user's friend list by user ID.
     *
     * @param id The ID of the user whose friend list will be retrieved.
     * @return A list of UserDTOs representing the friends in the user's friend list.
     * @throws NotFoundException If the user is not found in the database.
     * @throws FriendListNotFound If the user's friend list is null or not found.
     */
    public List<UserDTO> getAllFriendsById(int id) throws NotFoundException, FriendListNotFound {
        LOGGER.trace("Started getAllFriendsById for user ID {}", id);
        LOGGER.info("Fetching all friends of user with ID {}", id);
        User user = userRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("User with id " + id + " was not found."));
        LOGGER.debug("User with ID {} found in the database", id);

        FriendList fnList = user.getFriendList();
        LOGGER.trace("Retrieved friend list for user ID {}", id);
        List<User> allFriends = fnList.getFriendList();
        if (allFriends == null) {
            LOGGER.warn("Friend list is null for user ID {}", id);
            throw new FriendListNotFound("FriendList is null");
        }
        LOGGER.info("Successfully fetched all friends of user with ID {}", id);
        return createUserDTOList(allFriends);
    }

    /**
     * Checks if two users are friends.
     *
     * @param idUser The ID of the first user.
     * @param idUserFriend The ID of the second user.
     * @return True if both users are friends, false otherwise.
     * @throws NotFoundException If either user is not found in the database.
     */
    public boolean checkIfAreFriends(int idUser, int idUserFriend) throws NotFoundException {
        LOGGER.trace("Started checkIfAreFriends for user ID {} and user ID {}", idUser, idUserFriend);
        LOGGER.info("Checking if user with ID {} and user with ID {} are friends", idUser, idUserFriend);
        User user = userRepository.findById(idUser)
            .orElseThrow(() -> new NotFoundException("User with id " + idUser + " was not found."));
        LOGGER.debug("User with ID {} found in the database", idUser);

        User userFriend = userRepository.findById(idUserFriend)
            .orElseThrow(() -> new NotFoundException("User not found with Id: " + idUserFriend));
        LOGGER.debug("User with ID {} found in the database", idUserFriend);

        FriendList fnList = user.getFriendList();
        FriendList fnListFriend = userFriend.getFriendList();
        LOGGER.trace("Retrieved friend lists for both users");
        boolean areFriends = fnList.contains(userFriend) && fnListFriend.contains(user);
        LOGGER.info("Users with ID {} and ID {} are friends: {}", idUser, idUserFriend, areFriends);
        return areFriends;
    }

    /**
     * Finds all friends of a user with a matching first name or last name.
     *
     * @param idUser The ID of the user whose friend list will be searched.
     * @param firstname The first name to search for (optional).
     * @param lastname The last name to search for (optional).
     * @return A list of UserDTOs representing the matching friends.
     * @throws NotFoundException If the user is not found in the database.
     */
    public List<UserDTO> findAllFriendsWithName(int idUser, String firstname, String lastname) throws NotFoundException {
        LOGGER.trace("Started findAllFriendsWithName for user ID {}", idUser);
        LOGGER.info("Searching for friends of user with ID {} matching firstname '{}' or lastname '{}'", idUser, firstname, lastname);
        User user = userRepository.findById(idUser)
            .orElseThrow(() -> new NotFoundException("User with id " + idUser + " was not found."));
        LOGGER.debug("User with ID {} found in the database", idUser);

        FriendList friendList = user.getFriendList();
        LOGGER.trace("Retrieved friend list for user ID {}", idUser);
        List<User> allFriends = friendList.getFriendList();

        List<User> matchingFriends = new ArrayList<>();
        int minLength = 2;

        boolean hasValidFirstname = firstname != null && firstname.length() >= minLength;
        boolean hasValidLastname = lastname != null && lastname.length() >= minLength;

        for (User friend : allFriends) {
            boolean matchesFirst = hasValidFirstname
                && friend.getFirstname() != null
                && friend.getFirstname().toLowerCase().contains(firstname.toLowerCase());

            boolean matchesLast = hasValidLastname
                && friend.getFirstname() != null
                && friend.getFirstname().toLowerCase().contains(lastname.toLowerCase());

            if ((hasValidFirstname && matchesFirst) || (hasValidLastname && matchesLast)) {
                LOGGER.debug("Friend with ID {} matches the search criteria", friend.getId());
                matchingFriends.add(friend);
            }
        }

        LOGGER.info("Found {} matching friends for user with ID {}", matchingFriends.size(), idUser);
        return createUserDTOList(matchingFriends);
    }

    /**
     * Maps a User entity to a UserDTO.
     *
     * @param userEnitiy The User entity to map.
     * @return The mapped UserDTO.
     */
    @Generated("jacoco-exclude")
    private UserDTO createUserDTO(User userEnitiy) {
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
     * Maps a UserDTO to a User entity 
     *
     * @param userEnitiy The User entity to map.
     * @return The mapped UserDTO.
     */
  /*  private User createUser(UserDTO userDTO) {
        return new User()
        .setId(userDTO.getId())
        .setFirstname(userDTO.getFirstname())
        .setLastname(userDTO.getLastname())
        .setAge(userDTO.getAge())
        .setBirthday(userDTO.getBirthday())
        .setNumber(userDTO.getNumber())
        .setPassword(userDTO.getPassword()) 
        .setEmail(userDTO.getEmail())
        .setNotes(userDTO.getNotes()); 
    } */

    /**
     * Maps a list of User entities to a list of UserDTOs.
     *
     * @param user The list of User entities to map.
     * @return The list of mapped UserDTOs.
     */
    private List<UserDTO> createUserDTOList(List<User> user) {
        LOGGER.debug("Mapping list of User entities to list of UserDTOs");
        return user.stream()
            .map(this::createUserDTO) 
            .collect(Collectors.toList());
    }

}
