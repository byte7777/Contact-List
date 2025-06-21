package de.fhms.sweng.contactlist.inbound.controller.FriendListController;

import java.util.List;

import org.apache.tomcat.util.http.parser.Authorization;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.inbound.Security.JwtValidator;
import de.fhms.sweng.contactlist.inbound.dto.FriendListDTO;
import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Services.FriendListService.ManageFriendListService;

@RestController
@RequestMapping("/rest/friendList")
public class FriendListManageController {
    
    @Autowired
    private ManageFriendListService friendListService;
    @Autowired
    private JwtValidator jwtValidator;
   
   @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("/add-Friend/")
    public FriendListDTO addFriendToFriendList(@RequestHeader String Authorization, @RequestBody UserDTO newFriend) {
      int id = jwtValidator.getUserId(Authorization.substring(7));
      return friendListService.addUserToFriendListFromId(id, newFriend);
    }

    //TODO POSTMANTEST
   @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @PutMapping("/add-Friends/")
    public FriendListDTO addManyFriendsFromFriendList(@RequestHeader String Authorization, @RequestBody List<UserDTO> newFriends) {
      int id = jwtValidator.getUserId(Authorization.substring(7)); 
      return friendListService.addManyUserToFriendListFromId(id, newFriends);
    }
    

     //TODO POSTMANTEST
   @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @DeleteMapping("/remove-Friend/")
    public void removeFriendToFrinedList(@RequestHeader String Authorization, @RequestBody UserDTO oldFriend) {
      int id = jwtValidator.getUserId(Authorization.substring(7));
       this.friendListService.deleteUserFromFriendListFromId(id, oldFriend);
    }

     //TODO POSTMANTEST
   @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @DeleteMapping("/remove-Friends/")
    public void removeManyFriendsFromFriendList(@RequestHeader String Authorization, @RequestBody List<UserDTO> newFriends) {
      int id = jwtValidator.getUserId(Authorization.substring(7));
      this.friendListService.deleteManyUserFromFriendListFromId(id, newFriends);
   }




}
