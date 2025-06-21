package de.fhms.sweng.contactlist.inbound.controller.FriendListController;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.inbound.Security.JwtValidator;
import de.fhms.sweng.contactlist.inbound.dto.FriendListDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Services.FriendListService.ManageFriendListService;

/**
 * REST controller for managing the user's friend list.
 * Provides endpoints to add and remove friends for authenticated users.
 */
@RestController
@RequestMapping("/rest/friendList")
public class FriendListManageController {

    private static final Logger logger = LoggerFactory.getLogger(FriendListManageController.class);

    @Autowired
    private ManageFriendListService friendListService;
    @Autowired
    private JwtValidator jwtValidator;

    /**
     * Adds a single friend to the authenticated user's friend list.
     *
     * @param Authorization the JWT authorization header
     * @param newFriend     the user to add as a friend
     * @return the updated FriendListDTO
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("/add-Friend/")
    public FriendListDTO addFriendToFriendList(@RequestHeader String Authorization, @RequestBody UserDTO newFriend) {
        logger.trace("Received request to add a friend to the friend list.");
        int id = jwtValidator.getUserId(Authorization.substring(7));
        FriendListDTO result = friendListService.addUserToFriendListFromId(id, newFriend);
        logger.trace("Friend added for user id {}: {}", id, newFriend);
        return result;
    }

    /**
     * Adds multiple friends to the authenticated user's friend list.
     *
     * @param Authorization the JWT authorization header
     * @param newFriends    the list of users to add as friends
     * @return the updated FriendListDTO
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("/add-Friends/")
    public FriendListDTO addManyFriendsFromFriendList(@RequestHeader String Authorization, @RequestBody List<UserDTO> newFriends) {
        logger.trace("Received request to add multiple friends to the friend list.");
        int id = jwtValidator.getUserId(Authorization.substring(7));
        FriendListDTO result = friendListService.addManyUserToFriendListFromId(id, newFriends);
        logger.trace("Multiple friends added for user id {}: {}", id, newFriends);
        return result;
    }

    /**
     * Removes a single friend from the authenticated user's friend list.
     *
     * @param Authorization the JWT authorization header
     * @param oldFriend     the user to remove from the friend list
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @DeleteMapping("/remove-Friend/")
    public void removeFriendToFrinedList(@RequestHeader String Authorization, @RequestBody UserDTO oldFriend) {
        logger.trace("Received request to remove a friend from the friend list.");
        int id = jwtValidator.getUserId(Authorization.substring(7));
        friendListService.deleteUserFromFriendListFromId(id, oldFriend);
        logger.trace("Friend removed for user id {}: {}", id, oldFriend);
    }

    /**
     * Removes multiple friends from the authenticated user's friend list.
     *
     * @param Authorization the JWT authorization header
     * @param oldFriends    the list of users to remove from the friend list
     */
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @DeleteMapping("/remove-Friends/")
    public void removeManyFriendsFromFriendList(@RequestHeader String Authorization, @RequestBody List<UserDTO> oldFriends) {
        logger.trace("Received request to remove multiple friends from the friend list.");
        int id = jwtValidator.getUserId(Authorization.substring(7));
        friendListService.deleteManyUserFromFriendListFromId(id, oldFriends);
        logger.trace("Multiple friends removed for user id {}: {}", id, oldFriends);
    }
    
}