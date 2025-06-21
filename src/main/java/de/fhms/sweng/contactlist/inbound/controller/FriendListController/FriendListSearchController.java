package de.fhms.sweng.contactlist.inbound.controller.FriendListController;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Services.FriendListService.GetFriendListService;

/**
 * REST controller for searching and retrieving friends from a user's friend list.
 * Provides endpoints to get one friend, all friends, check friendship status, and search friends by name.
 */
@RestController
@RequestMapping("/rest/friendList")
public class FriendListSearchController {

    private static final Logger logger = LoggerFactory.getLogger(FriendListSearchController.class);

    @Autowired
    private GetFriendListService friendListService;

    /**
     * Retrieves a specific friend from the user's friend list.
     *
     * @param idUser   the user's ID
     * @param idFriend the friend's ID
     * @return the UserDTO of the friend
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @GetMapping("/getOneFriend/{idUser}/{idFriend}")
    public UserDTO getOneFriendFromFriendList(@PathVariable int idUser, @PathVariable int idFriend) {
        logger.trace("Request to get friend with id {} for user {}", idFriend, idUser);
        return friendListService.getOneFriendFromFriendListById(idUser, idFriend);
    }

    /**
     * Retrieves all friends for a given user.
     *
     * @param idUser the user's ID
     * @return a list of UserDTOs representing the user's friends
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @GetMapping("/getAll/{idUser}")
    public List<UserDTO> getAllFriendFromFriendList(@PathVariable int idUser) {
        logger.trace("Request to get all friends for user {}", idUser);
        return friendListService.getAllFriendsById(idUser);
    }

    /**
     * Checks if two users are friends.
     *
     * @param idUser       the first user's ID
     * @param idUserFriend the second user's ID
     * @return true if they are friends, false otherwise
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @GetMapping("/isFriends/{idUser}/{idUserFriend}")
    public boolean isFriend(@PathVariable int idUser, @PathVariable int idUserFriend) {
        logger.trace("Request to check if user {} and user {} are friends", idUser, idUserFriend);
        return friendListService.checkIfAreFriends(idUser, idUserFriend);
    }

    /**
     * Retrieves all friends for a user filtered by first and last name.
     *
     * @param id        the user's ID
     * @param firstname the friend's first name
     * @param lastname  the friend's last name
     * @return a list of UserDTOs matching the search criteria
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @GetMapping("/getAll/{id}/{firstname}/{lastname}")
    public List<UserDTO> getAllFriendsFromFriendList(@PathVariable int id, @PathVariable String firstname, @PathVariable String lastname) {
        logger.trace("Request to get all friends for user {} with firstname '{}' and lastname '{}'", id, firstname, lastname);
        return friendListService.findAllFriendsWithName(id, firstname, lastname);
    }
}