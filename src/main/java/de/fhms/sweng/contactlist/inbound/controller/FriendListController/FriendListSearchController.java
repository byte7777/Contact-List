package de.fhms.sweng.contactlist.inbound.controller.FriendListController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import de.fhms.sweng.contactlist.inbound.dto.UserDTO;
import de.fhms.sweng.contactlist.model.Services.FriendListService.GetFriendListService;

@RestController
@RequestMapping("/rest/friendList")
public class FriendListSearchController {
    
    @Autowired
    private GetFriendListService friendListService; 
    
    @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @GetMapping("/getOneFriend/{idUser}/{idFriend}")
    public UserDTO getOneFriendFromFriendList(@PathVariable int idUser, @PathVariable int idFriend){
        return friendListService.getOneFriendFromFriendListById(idUser, idFriend);
    }

     @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @GetMapping("/getAll/{idUser}")
    public List<UserDTO> getAllFriendFromFriendList(@PathVariable int idUser){
        return friendListService.getAllFriendsById(idUser);
    }

   @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @GetMapping("/isFriends/{idUser}/{idUserFriend}") 
    public boolean isFriend(@PathVariable int idUser, @PathVariable int idUserFriend) {
        return friendListService.checkIfAreFriends(idUser, idUserFriend);
    }

     @PreAuthorize("((hasAuthority('ROLE_USER') and isAuthenticated()) or hasAuthority('ROLE_ADMIN'))")
    @GetMapping("/getAll/{id}/{firstname}/{lastname}") 
    public List<UserDTO> getAllFriendsFromFriendList(@PathVariable int id, @PathVariable String firstname, @PathVariable String lastname) {
        return friendListService.findAllFriendsWithName(id, firstname, lastname);
    } 

}
